package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.Optional;

public class Enrollment {
    private final Student student;
    private final Course course;
    private final LocalDateTime enrolledAt = LocalDateTime.now();
    private Integer marks; // 0-100
    private Grade grade;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public LocalDateTime getEnrolledAt() { return enrolledAt; }

    public Optional<Integer> getMarks() { return Optional.ofNullable(marks); }
    public Optional<Grade> getGrade() { return Optional.ofNullable(grade); }

    public void recordMarks(int marks) {
        this.marks = marks;
        this.grade = toGrade(marks);
    }

    private Grade toGrade(int marks) {
        if (marks >= 90) return Grade.S;
        if (marks >= 80) return Grade.A;
        if (marks >= 70) return Grade.B;
        if (marks >= 60) return Grade.C;
        if (marks >= 50) return Grade.D;
        if (marks >= 40) return Grade.E;
        return Grade.F;
    }

    @Override
    public String toString() {
        return student.getRegNo() + "->" + course.getCode() + getGrade().map(g -> ":" + g).orElse("");
    }
}


