package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.CourseDAO;
import com.mycompany.edulms10.dao.EnrollmentDAO;
import com.mycompany.edulms10.dao.LessonDAO;
import com.mycompany.edulms10.model.Course;
import com.mycompany.edulms10.model.Student;
import com.mycompany.edulms10.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/course")
public class CourseDetailsServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private final LessonDAO lessonDAO = new LessonDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int courseId = Integer.parseInt(request.getParameter("id"));
            Course course = courseDAO.findById(courseId);
            if (course == null) {
                response.sendRedirect(request.getContextPath() + "/courses");
                return;
            }
            HttpSession session = request.getSession(false);
            User user = (session == null) ? null : (User) session.getAttribute("currentUser");
            boolean enrolled = user != null && enrollmentDAO.isEnrolled(user.getId(), courseId);
            request.setAttribute("course", course);
            request.setAttribute("enrolled", enrolled);
            request.setAttribute("canEnroll", user instanceof Student && !enrolled);
            if (enrolled) {
                request.setAttribute("lessons", lessonDAO.findByCourse(courseId));
            }
        } catch (SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/courses");
            return;
        }
        request.getRequestDispatcher("/course.jsp").forward(request, response);
    }
}