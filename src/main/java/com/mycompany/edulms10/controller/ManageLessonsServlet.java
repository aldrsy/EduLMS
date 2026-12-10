package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.CourseDAO;
import com.mycompany.edulms10.dao.LessonDAO;
import com.mycompany.edulms10.exception.EduLmsException;
import com.mycompany.edulms10.model.Course;
import com.mycompany.edulms10.model.Lesson;
import com.mycompany.edulms10.model.Teacher;
import com.mycompany.edulms10.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/teacher/lessons")
public class ManageLessonsServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();
    private final LessonDAO lessonDAO = new LessonDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Teacher teacher = currentTeacher(request);
        if (teacher == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            Course course = courseDAO.findById(courseId);
            if (!owns(teacher, course)) {
                response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
                return;
            }
            showPage(request, response, course, null);
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Teacher teacher = currentTeacher(request);
        if (teacher == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            Course course = courseDAO.findById(courseId);
            if (!owns(teacher, course)) {
                response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
                return;
            }
            try {
                handleAction(request, course);
                response.sendRedirect(request.getContextPath() + "/teacher/lessons?courseId=" + courseId);
            } catch (EduLmsException e) {
                showPage(request, response, course, e.getMessage());
            }
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
        }
    }

    private void handleAction(HttpServletRequest request, Course course)
            throws EduLmsException, SQLException {
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            String title = request.getParameter("title");
            String videoUrl = request.getParameter("videoUrl");
            if (title == null || title.isBlank()) {
                throw new EduLmsException("عنوان الدرس مطلوب");
            }
            if (videoUrl == null || videoUrl.isBlank()) {
                throw new EduLmsException("رابط الفيديو مطلوب");
            }
            Lesson lesson = new Lesson();
            lesson.setTitle(title.trim());
            lesson.setVideoUrl(videoUrl.trim());
            lesson.setCourse(course);
            lessonDAO.save(lesson);
        } else if ("delete".equals(action)) {
            int lessonId = Integer.parseInt(request.getParameter("lessonId"));
            Lesson lesson = lessonDAO.findById(lessonId);
            if (lesson != null && lesson.getCourse().getId() == course.getId()) {
                lessonDAO.delete(lessonId);
            }
        }
    }

    private void showPage(HttpServletRequest request, HttpServletResponse response,
                          Course course, String error)
            throws SQLException, ServletException, IOException {
        request.setAttribute("course", course);
        request.setAttribute("lessons", lessonDAO.findByCourse(course.getId()));
        request.setAttribute("error", error);
        request.getRequestDispatcher("/teacher/lessons.jsp").forward(request, response);
    }

    private Teacher currentTeacher(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");
        return (user instanceof Teacher) ? (Teacher) user : null;
    }

    private boolean owns(Teacher teacher, Course course) {
        return course != null && course.getTeacher() != null
                && course.getTeacher().getId() == teacher.getId();
    }
}