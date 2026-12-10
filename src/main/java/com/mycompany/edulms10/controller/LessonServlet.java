package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.CourseDAO;
import com.mycompany.edulms10.dao.EnrollmentDAO;
import com.mycompany.edulms10.dao.LessonDAO;
import com.mycompany.edulms10.model.Course;
import com.mycompany.edulms10.model.Lesson;
import com.mycompany.edulms10.model.Student;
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

@WebServlet("/lesson")
public class LessonServlet extends HttpServlet {

    private final LessonDAO lessonDAO = new LessonDAO();
    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int lessonId = Integer.parseInt(request.getParameter("id"));
            Lesson lesson = lessonDAO.findById(lessonId);
            if (lesson == null) {
                response.sendRedirect(request.getContextPath() + "/courses");
                return;
            }
            int courseId = lesson.getCourse().getId();
            Course course = courseDAO.findById(courseId);
            boolean enrolledStudent = user instanceof Student
                    && enrollmentDAO.isEnrolled(user.getId(), courseId);
            boolean ownerTeacher = user instanceof Teacher && course != null
                    && course.getTeacher() != null
                    && course.getTeacher().getId() == user.getId();
            if (!enrolledStudent && !ownerTeacher) {
                response.sendRedirect(request.getContextPath() + "/courses");
                return;
            }
            request.setAttribute("lesson", lesson);
            request.setAttribute("course", course);
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/courses");
            return;
        }
        request.getRequestDispatcher("/lesson.jsp").forward(request, response);
    }
}