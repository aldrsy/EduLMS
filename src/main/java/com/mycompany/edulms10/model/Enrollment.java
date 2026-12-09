package com.mycompany.edulms10.model;

import java.time.LocalDateTime;

public class Enrollment {

    private int id;
    private Student student;
    private Course course;
    private LocalDateTime enrolledAt;

    public Enrollment() {
    }

    public Enrollment(int id, Student student, Course course, LocalDateTime enrolledAt) {
        this.id = id;
        this.student = student;
        this.course = course;
        this.enrolledAt = enrolledAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public LocalDateTime getEnrolledAt() { return enrolledAt; }
    public void setEnrolledAt(LocalDateTime enrolledAt) { this.enrolledAt = enrolledAt; }
}