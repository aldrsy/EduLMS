package com.mycompany.edulms10.dao;

import com.mycompany.edulms10.model.Course;
import com.mycompany.edulms10.model.Lesson;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LessonDAO {

    public void save(Lesson lesson) throws SQLException {
        String sql = "INSERT INTO lessons (course_id, title, video_url) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, lesson.getCourse().getId());
            ps.setString(2, lesson.getTitle());
            ps.setString(3, lesson.getVideoUrl());
            ps.executeUpdate();
        }
    }

    public List<Lesson> findByCourse(int courseId) throws SQLException {
        String sql = "SELECT id, course_id, title, video_url FROM lessons WHERE course_id = ? ORDER BY id";
        List<Lesson> lessons = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lessons.add(mapLesson(rs));
                }
            }
        }
        return lessons;
    }

    public Lesson findById(int id) throws SQLException {
        String sql = "SELECT id, course_id, title, video_url FROM lessons WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapLesson(rs);
                }
                return null;
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM lessons WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private Lesson mapLesson(ResultSet rs) throws SQLException {
        Course course = new Course();
        course.setId(rs.getInt("course_id"));

        Lesson lesson = new Lesson();
        lesson.setId(rs.getInt("id"));
        lesson.setTitle(rs.getString("title"));
        lesson.setVideoUrl(rs.getString("video_url"));
        lesson.setCourse(course);
        return lesson;
    }
}