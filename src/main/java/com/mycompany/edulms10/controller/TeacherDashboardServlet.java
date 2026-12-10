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
import java.util.List;

@WebServlet("/teacher/dashboard")
public class TeacherDashboardServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");
        if (!(user instanceof Teacher)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            List<Course> courses = courseDAO.findByTeacher(user.getId());
            request.setAttribute("courses", courses);
        } catch (SQLException e) {
            request.setAttribute("error", "تعذر تحميل الدورات");
        }
        request.getRequestDispatcher("/teacher/dashboard.jsp").forward(request, response);
    }
}