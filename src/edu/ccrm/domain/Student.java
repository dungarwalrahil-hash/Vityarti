package edu.ccrm.domain;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Student extends Person {
    public enum Status { ACTIVE, INACTIVE }

    private final String regNo;
    private Status status;
    private final Set<String> enrolledCourseCodes = new HashSet<>();
    private final LocalDateTime createdAt = LocalDateTime.now();

    public Student(long id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        assert regNo != null;
        this.regNo = regNo;
        this.status = Status.ACTIVE;
    }

    public String getRegNo() { return regNo; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public Set<String> getEnrolledCourseCodes() { return enrolledCourseCodes; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String profile() {
        return toString();
    }

    @Override
    public String toString() {
        return super.toString() + " regNo=" + regNo + " status=" + status;
    }

    public static class Name { // inner class example
        private final String value;
        public Name(String value) { this.value = Objects.requireNonNull(value); }
        public String value() { return value; }
    }
}

package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student extends Person {
    public enum Status { ACTIVE, INACTIVE }

    private String regNo;
    private Status status;
    private final List<Enrollment> enrollments;

    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = Objects.requireNonNull(regNo, "regNo");
        this.status = Status.ACTIVE;
        this.enrollments = new ArrayList<>();
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = Objects.requireNonNull(regNo, "regNo");
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = Objects.requireNonNull(status, "status");
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(Objects.requireNonNull(enrollment));
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public String profile() {
        return toString();
    }
}


