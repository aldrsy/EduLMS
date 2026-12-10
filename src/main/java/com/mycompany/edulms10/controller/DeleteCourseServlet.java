package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.CourseDAO;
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

@WebServlet("/teacher/delete-course")
public class DeleteCourseServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");
        if (!(user instanceof Teacher)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        Teacher teacher = (Teacher) user;
        try {
            int courseId = Integer.parseInt(request.getParameter("id"));
            Course course = courseDAO.findById(courseId);
            if (course != null && course.getTeacher() != null
                    && course.getTeacher().getId() == teacher.getId()) {
                courseDAO.delete(courseId);
            }
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
            return;
        }
        response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
    }
}