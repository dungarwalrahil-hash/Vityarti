package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student extends Person {
    public enum Status { ACTIVE, INACTIVE }

    private String regNo;
    private Status status;
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final LocalDate joinedDate = LocalDate.now();

    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = regNo;
        this.status = Status.ACTIVE;
    }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public LocalDate getJoinedDate() { return joinedDate; }

    public List<Enrollment> getEnrollments() { return Collections.unmodifiableList(enrollments); }
    public void addEnrollment(Enrollment e) { enrollments.add(e); }
    public void removeEnrollment(Enrollment e) { enrollments.remove(e); }

    @Override
    public String profileLine() {
        return "Student{" + getId() + ", " + regNo + ", " + getFullName() + ", " + getEmail() + ", " + status + "}";
    }
}


