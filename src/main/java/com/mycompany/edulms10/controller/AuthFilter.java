package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.model.Admin;
import com.mycompany.edulms10.model.Student;
import com.mycompany.edulms10.model.Teacher;
import com.mycompany.edulms10.model.User;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {"/teacher/*", "/admin/*", "/mycourses", "/enroll"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        String path = request.getServletPath();

        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        boolean allowed;
        if (path.startsWith("/admin/")) {
            allowed = user instanceof Admin;
        } else if (path.startsWith("/teacher/")) {
            allowed = user instanceof Teacher;
        } else {
            allowed = user instanceof Student;
        }

        if (!allowed) {
            response.sendRedirect(request.getContextPath() + "/courses");
            return;
        }

        chain.doFilter(request, response);
    }
}