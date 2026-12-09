package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.EnrollmentDAO;
import com.mycompany.edulms10.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/mycourses")
public class MyCoursesServlet extends HttpServlet {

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
            request.setAttribute("enrollments", enrollmentDAO.findByStudent(user.getId()));
        } catch (SQLException e) {
            request.setAttribute("error", "تعذر تحميل دوراتك");
        }
        request.getRequestDispatcher("/mycourses.jsp").forward(request, response);
    }
}