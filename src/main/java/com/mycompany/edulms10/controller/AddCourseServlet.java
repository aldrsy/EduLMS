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

@WebServlet("/teacher/add-course")
public class AddCourseServlet extends HttpServlet {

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
        request.getRequestDispatcher("/teacher/add-course.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");
        if (!(user instanceof Teacher)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        try {
            if (title == null || title.isBlank()) {
                throw new EduLmsException("عنوان الدورة مطلوب");
            }
            Course course = new Course();
            course.setTitle(title.trim());
            course.setDescription(description == null ? "" : description.trim());
            course.setTeacher((Teacher) user);
            courseDAO.save(course);
            response.sendRedirect(request.getContextPath() + "/teacher/dashboard");
        } catch (EduLmsException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/teacher/add-course.jsp").forward(request, response);
        } catch (SQLException e) {
            request.setAttribute("error", "حدث خطأ في قاعدة البيانات");
            request.getRequestDispatcher("/teacher/add-course.jsp").forward(request, response);
        }
    }
}