package edu.ccrm.service;

import edu.ccrm.exceptions.MaxCreditLimitExceededException;

public interface EnrollmentService {
    void enroll(long studentId, String courseCode) throws MaxCreditLimitExceededException;
    void unenroll(long studentId, String courseCode);
    void recordMarks(long studentId, String courseCode, double marks);
}

package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import edu.ccrm.domain.Semester;
import edu.ccrm.exceptions.DuplicateEnrollmentException;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;

import java.util.*;

public class EnrollmentService {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final int maxCreditsPerSemester;

    public EnrollmentService(int maxCreditsPerSemester) {
        this.maxCreditsPerSemester = maxCreditsPerSemester;
    }

    public Enrollment enroll(Student student, Course course, Semester semester)
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException {
        boolean exists = enrollments.stream().anyMatch(e -> e.getStudent() == student && e.getCourse() == course);
        if (exists) throw new DuplicateEnrollmentException("Student already enrolled in course");

        int currentCredits = enrollments.stream()
                .filter(e -> e.getStudent() == student && e.getSemester() == semester)
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();
        if (currentCredits + course.getCredits() > maxCreditsPerSemester) {
            throw new MaxCreditLimitExceededException("Max credits per semester exceeded");
        }

        Enrollment enrollment = new Enrollment(student, course, semester);
        enrollments.add(enrollment);
        student.addEnrollment(enrollment);
        return enrollment;
    }

    public void unenroll(Student student, Course course) {
        enrollments.removeIf(e -> e.getStudent() == student && e.getCourse() == course);
        student.getEnrollments().removeIf(e -> e.getCourse() == course);
    }

    public void recordGrade(Student student, Course course, Grade grade) {
        enrollments.stream()
                .filter(e -> e.getStudent() == student && e.getCourse() == course)
                .findFirst()
                .ifPresent(e -> e.setGrade(grade));
    }

    public List<Enrollment> list() {
        return new ArrayList<>(enrollments);
    }
}


