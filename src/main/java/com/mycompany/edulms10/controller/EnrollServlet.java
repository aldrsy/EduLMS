package com.mycompany.edulms10.controller;

import com.mycompany.edulms10.dao.CourseDAO;
import com.mycompany.edulms10.dao.EnrollmentDAO;
import com.mycompany.edulms10.exception.AlreadyEnrolledException;
import com.mycompany.edulms10.exception.CourseUnavailableException;
import com.mycompany.edulms10.exception.EduLmsException;
import com.mycompany.edulms10.model.Course;
import com.mycompany.edulms10.model.Enrollment;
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

@WebServlet("/enroll")
public class EnrollServlet extends HttpServlet {

    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("currentUser");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        try {
            if (!(user instanceof Student)) {
                throw new EduLmsException("هذه الخدمة للطلاب فقط");
            }
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            Course course = courseDAO.findById(courseId);
            if (course == null) {
                throw new CourseUnavailableException("الدورة غير متاحة");
            }
            Enrollment enrollment = new Enrollment();
            enrollment.setStudent((Student) user);
            enrollment.setCourse(course);
            enrollmentDAO.save(enrollment);
            response.sendRedirect(request.getContextPath() + "/mycourses");
        } catch (AlreadyEnrolledException e) {
            response.sendRedirect(request.getContextPath() + "/mycourses");
        } catch (EduLmsException | SQLException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/courses");
        }
    }
}