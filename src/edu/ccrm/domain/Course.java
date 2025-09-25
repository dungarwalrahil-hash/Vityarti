package edu.ccrm.domain;

import java.util.Objects;

public class Course {
    private final String code;
    private final String title;
    private final int credits;
    private final String instructor;
    private final Semester semester;
    private final String department;
    private boolean active = true;

    private Course(Builder b) {
        this.code = Objects.requireNonNull(b.code);
        this.title = Objects.requireNonNull(b.title);
        this.credits = b.credits;
        this.instructor = b.instructor;
        this.semester = Objects.requireNonNull(b.semester);
        this.department = Objects.requireNonNull(b.department);
        assert credits >= 0 && credits <= 6 : "credit bounds";
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public String getInstructor() { return instructor; }
    public Semester getSemester() { return semester; }
    public String getDepartment() { return department; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }

    @Override public String toString() {
        return code + " - " + title + " (" + credits + ") " + semester + " [" + department + "]";
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder { // static nested class
        private String code;
        private String title;
        private int credits;
        private String instructor;
        private Semester semester;
        private String department;

        public Builder code(String code) { this.code = code; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder credits(int credits) { this.credits = credits; return this; }
        public Builder instructor(String instructor) { this.instructor = instructor; return this; }
        public Builder semester(Semester semester) { this.semester = semester; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Course build() { return new Course(this); }
    }
}

package edu.ccrm.domain;

import java.util.Objects;

public class Course {
    private final String code;
    private final String title;
    private final int credits;
    private final String department;
    private final Semester semester;
    private final Instructor instructor;
    private boolean active;

    private Course(Builder builder) {
        this.code = Objects.requireNonNull(builder.code, "code");
        this.title = Objects.requireNonNull(builder.title, "title");
        this.credits = builder.credits;
        this.department = Objects.requireNonNull(builder.department, "department");
        this.semester = Objects.requireNonNull(builder.semester, "semester");
        this.instructor = builder.instructor;
        this.active = true;
        assert credits >= 0 && credits <= 6 : "Credits must be 0..6";
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public String getDepartment() { return department; }
    public Semester getSemester() { return semester; }
    public Instructor getInstructor() { return instructor; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }

    @Override
    public String toString() {
        return code + " - " + title + " (" + credits + ")";
    }

    public static class Builder {
        private String code;
        private String title;
        private int credits;
        private String department;
        private Semester semester;
        private Instructor instructor;

        public Builder code(String code) { this.code = code; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder credits(int credits) { this.credits = credits; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder semester(Semester semester) { this.semester = semester; return this; }
        public Builder instructor(Instructor instructor) { this.instructor = instructor; return this; }
        public Course build() { return new Course(this); }
    }
}


