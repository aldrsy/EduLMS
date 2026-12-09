package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.exception.InvalidCredentialsException;
import com.mycompany.edulms10.model.User;
import com.mycompany.edulms10.service.AuthService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            if (email == null || password == null) {
                throw new InvalidCredentialsException("البريد الإلكتروني أو كلمة المرور غير صحيحة");
            }
            User user = authService.login(email.trim(), password);
            HttpSession session = request.getSession();
            session.setAttribute("currentUser", user);
            response.sendRedirect(request.getContextPath() + "/" + user.getDashboardUrl());
        } catch (InvalidCredentialsException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "حدث خطأ في قاعدة البيانات");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}