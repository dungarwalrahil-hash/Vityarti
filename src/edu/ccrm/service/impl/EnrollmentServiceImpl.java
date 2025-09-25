package edu.ccrm.service.impl;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;
import edu.ccrm.exceptions.DuplicateEnrollmentException;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;
import edu.ccrm.service.EnrollmentService;

public class EnrollmentServiceImpl implements EnrollmentService {
    private final DataStore store = DataStore.getInstance();

    private String key(long studentId, String courseCode) { return studentId + "|" + courseCode; }

    @Override
    public void enroll(long studentId, String courseCode) throws MaxCreditLimitExceededException {
        Student s = store.students().get(studentId);
        Course c = store.courses().get(courseCode);
        if (s == null || c == null || !c.isActive() || s.getStatus() != Student.Status.ACTIVE) return;
        String k = key(studentId, courseCode);
        if (store.enrollments().containsKey(k)) {
            throw new DuplicateEnrollmentException("Already enrolled in " + courseCode);
        }
        int currentCredits = s.getEnrolledCourseCodes().stream()
                .map(store.courses()::get)
                .filter(course -> course != null)
                .mapToInt(Course::getCredits)
                .sum();
        if (currentCredits + c.getCredits() > 20) {
            throw new MaxCreditLimitExceededException("Max credit limit exceeded");
        }
        store.enrollments().put(k, new Enrollment(studentId, courseCode));
        s.getEnrolledCourseCodes().add(courseCode);
    }

    @Override
    public void unenroll(long studentId, String courseCode) {
        String k = key(studentId, courseCode);
        store.enrollments().remove(k);
        Student s = store.students().get(studentId);
        if (s != null) s.getEnrolledCourseCodes().remove(courseCode);
    }

    @Override
    public void recordMarks(long studentId, String courseCode, double marks) {
        Enrollment e = store.enrollments().get(key(studentId, courseCode));
        if (e != null) e.recordMarks(marks);
    }
}


