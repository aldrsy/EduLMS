package com.mycompany.edulms10.dao;

import com.mycompany.edulms10.model.Course;
import com.mycompany.edulms10.model.Teacher;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    private static final String BASE_SELECT =
            "SELECT c.id, c.title, c.description, c.image_path, "
            + "u.id AS teacher_id, u.username, u.email "
            + "FROM courses c JOIN users u ON c.teacher_id = u.id ";

    public void save(Course course) throws SQLException {
        String sql = "INSERT INTO courses (title, description, image_path, teacher_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setString(3, course.getImagePath());
            ps.setInt(4, course.getTeacher().getId());
            ps.executeUpdate();
        }
    }

    public void update(Course course) throws SQLException {
        String sql = "UPDATE courses SET title = ?, description = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, course.getTitle());
            ps.setString(2, course.getDescription());
            ps.setInt(3, course.getId());
            ps.executeUpdate();
        }
    }

    public List<Course> findAll() throws SQLException {
        String sql = BASE_SELECT + "ORDER BY c.id";
        List<Course> courses = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                courses.add(mapCourse(rs));
            }
        }
        return courses;
    }

    public Course findById(int id) throws SQLException {
        String sql = BASE_SELECT + "WHERE c.id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapCourse(rs);
                }
                return null;
            }
        }
    }

    public List<Course> findByTeacher(int teacherId) throws SQLException {
        String sql = BASE_SELECT + "WHERE c.teacher_id = ? ORDER BY c.id";
        List<Course> courses = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    courses.add(mapCourse(rs));
                }
            }
        }
        return courses;
    }

    public List<Course> search(String keyword) throws SQLException {
        String sql = BASE_SELECT + "WHERE c.title LIKE ? OR c.description LIKE ? ORDER BY c.id";
        String pattern = "%" + keyword + "%";
        List<Course> courses = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    courses.add(mapCourse(rs));
                }
            }
        }
        return courses;
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM courses WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Course mapCourse(ResultSet rs) throws SQLException {
        Teacher teacher = new Teacher(
                rs.getInt("teacher_id"),
                rs.getString("username"),
                rs.getString("email"),
                null);

        Course course = new Course();
        course.setId(rs.getInt("id"));
        course.setTitle(rs.getString("title"));
        course.setDescription(rs.getString("description"));
        course.setImagePath(rs.getString("image_path"));
        course.setTeacher(teacher);
        return course;
    }
}