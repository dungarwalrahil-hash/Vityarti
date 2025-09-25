package edu.ccrm.domain;

import java.time.LocalDateTime;

public class Enrollment {
    private final long studentId;
    private final String courseCode;
    private final LocalDateTime enrolledAt = LocalDateTime.now();
    private Double marks; // nullable
    private Grade grade; // derived

    public Enrollment(long studentId, String courseCode) {
        this.studentId = studentId;
        this.courseCode = courseCode;
    }

    public long getStudentId() { return studentId; }
    public String getCourseCode() { return courseCode; }
    public LocalDateTime getEnrolledAt() { return enrolledAt; }
    public Double getMarks() { return marks; }
    public Grade getGrade() { return grade; }

    public void recordMarks(double marks) {
        this.marks = marks;
        this.grade = Grade.fromMarks(marks);
    }

    @Override public String toString() {
        return "Enrollment{" + studentId + ", " + courseCode + ", marks=" + marks + ", grade=" + grade + "}";
    }
}

package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Enrollment {
    private final Student student;
    private final Course course;
    private final Semester semester;
    private final LocalDate enrollmentDate;
    private Grade grade; // nullable until recorded

    public Enrollment(Student student, Course course, Semester semester) {
        this.student = Objects.requireNonNull(student);
        this.course = Objects.requireNonNull(course);
        this.semester = Objects.requireNonNull(semester);
        this.enrollmentDate = LocalDate.now();
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Semester getSemester() { return semester; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public Grade getGrade() { return grade; }
    public void setGrade(Grade grade) { this.grade = grade; }

    @Override
    public String toString() {
        return student.getRegNo() + " → " + course.getCode() + " (" + semester + ")" + (grade != null ? " : " + grade : "");
    }
}


