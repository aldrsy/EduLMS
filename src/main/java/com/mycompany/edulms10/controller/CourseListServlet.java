package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.CourseDAO;
import com.mycompany.edulms10.model.Course;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/courses")
public class CourseListServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("q");
        try {
            List<Course> courses;
            if (keyword == null || keyword.isBlank()) {
                courses = courseDAO.findAll();
            } else {
                courses = courseDAO.search(keyword.trim());
            }
            request.setAttribute("courses", courses);
            request.setAttribute("keyword", keyword);
        } catch (SQLException e) {
            request.setAttribute("error", "تعذر تحميل الدورات");
        }
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}