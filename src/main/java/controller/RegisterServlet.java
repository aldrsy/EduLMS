package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.exception.EduLmsException;
import com.mycompany.edulms10.service.AuthService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try {
            if (username == null || email == null || password == null
                    || username.isBlank() || email.isBlank() || password.isBlank()) {
                throw new EduLmsException("يرجى تعبئة جميع الحقول");
            }
            authService.register(username.trim(), email.trim(), password, role);
            response.sendRedirect(request.getContextPath() + "/login");
        } catch (EduLmsException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "حدث خطأ في قاعدة البيانات");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}