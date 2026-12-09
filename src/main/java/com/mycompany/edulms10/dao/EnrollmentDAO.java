package com.mycompany.edulms10.dao;

import com.mycompany.edulms10.exception.AlreadyEnrolledException;
import com.mycompany.edulms10.model.Course;
import com.mycompany.edulms10.model.Enrollment;
import com.mycompany.edulms10.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {

    public void save(Enrollment enrollment) throws SQLException, AlreadyEnrolledException {
        if (isEnrolled(enrollment.getStudent().getId(), enrollment.getCourse().getId())) {
            throw new AlreadyEnrolledException("الطالب مسجل في هذه الدورة مسبقًا");
        }
        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, enrollment.getStudent().getId());
            ps.setInt(2, enrollment.getCourse().getId());
            ps.executeUpdate();
        }
    }

    public boolean isEnrolled(int studentId, int courseId) throws SQLException {
        String sql = "SELECT 1 FROM enrollments WHERE student_id = ? AND course_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public List<Enrollment> findByStudent(int studentId) throws SQLException {
        String sql = "SELECT e.id, e.enrolled_at, c.id AS course_id, c.title, c.description, c.image_path "
                + "FROM enrollments e JOIN courses c ON e.course_id = c.id "
                + "WHERE e.student_id = ? ORDER BY e.id";
        List<Enrollment> enrollments = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    enrollments.add(mapEnrollment(rs, studentId));
                }
            }
        }
        return enrollments;
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM enrollments WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Enrollment mapEnrollment(ResultSet rs, int studentId) throws SQLException {
        Student student = new Student();
        student.setId(studentId);

        Course course = new Course();
        course.setId(rs.getInt("course_id"));
        course.setTitle(rs.getString("title"));
        course.setDescription(rs.getString("description"));
        course.setImagePath(rs.getString("image_path"));

        Enrollment enrollment = new Enrollment();
        enrollment.setId(rs.getInt("id"));
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        String enrolledAt = rs.getString("enrolled_at");
        if (enrolledAt != null) {
            enrollment.setEnrolledAt(LocalDateTime.parse(enrolledAt.replace(' ', 'T')));
        }
        return enrollment;
    }
}