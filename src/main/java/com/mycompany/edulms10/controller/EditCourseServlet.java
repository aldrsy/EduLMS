package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.CourseDAO;
import com.mycompany.edulms10.exception.EduLmsException;
import com.mycompany.edulms10.model.Course;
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

@WebServlet("/teacher/edit-course")
public class EditCourseServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Teacher teacher = currentTeacher(request);
        if (teacher == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int courseId = Integer.parseInt(request.getParameter("id"));
            Course course = courseDAO.findById(courseId);
            if (!owns(teacher, course)) {
                response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
                return;
            }
            request.setAttribute("course", course);
            request.getRequestDispatcher("/teacher/edit-course.jsp").forward(request, response);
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
        Course course = null;
        try {
            int courseId = Integer.parseInt(request.getParameter("id"));
            course = courseDAO.findById(courseId);
            if (!owns(teacher, course)) {
                response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
                return;
            }
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            if (title == null || title.isBlank()) {
                throw new EduLmsException("عنوان الدورة مطلوب");
            }
            course.setTitle(title.trim());
            course.setDescription(description == null ? "" : description.trim());
            courseDAO.update(course);
            response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
        } catch (EduLmsException e) {
            request.setAttribute("course", course);
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/teacher/edit-course.jsp").forward(request, response);
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
        }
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