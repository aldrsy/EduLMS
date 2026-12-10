package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.UserDAO;
import com.mycompany.edulms10.model.Admin;
import com.mycompany.edulms10.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/users")
public class AdminUsersServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (currentAdmin(request) == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            request.setAttribute("users", userDAO.findAll());
        } catch (SQLException e) {
            request.setAttribute("error", "تعذر تحميل المستخدمين");
        }
        request.getRequestDispatcher("/admin/users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Admin admin = currentAdmin(request);
        if (admin == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            int userId = Integer.parseInt(request.getParameter("id"));
            if (userId != admin.getId()) {
                userDAO.delete(userId);
            }
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/users");
            return;
        }
        response.sendRedirect(request.getContextPath() + "/admin/users");
    }

    private Admin currentAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");
        return (user instanceof Admin) ? (Admin) user : null;
    }
}