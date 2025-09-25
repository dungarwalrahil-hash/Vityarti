package edu.ccrm.service.impl;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;
import edu.ccrm.service.TranscriptService;

import java.util.Map;

public class TranscriptServiceImpl implements TranscriptService {
    private final DataStore store = DataStore.getInstance();

    @Override
    public String printTranscript(long studentId) {
        Student s = store.students().get(studentId);
        if (s == null) return "Student not found";
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript for ").append(s.getFullName()).append(" ("+s.getRegNo()+")\n");
        double totalPts = 0;
        int totalCredits = 0;
        for (Map.Entry<String, Enrollment> e : store.enrollments().entrySet()) {
            Enrollment en = e.getValue();
            if (en.getStudentId() != studentId) continue;
            Course c = store.courses().get(en.getCourseCode());
            sb.append(c.getCode()).append(' ').append(c.getTitle())
                    .append(" -> marks:").append(en.getMarks()).append(" grade:").append(en.getGrade()).append('\n');
            if (en.getGrade() != null) {
                totalPts += en.getGrade().getPoints() * c.getCredits();
                totalCredits += c.getCredits();
            }
        }
        double gpa = totalCredits == 0 ? 0.0 : totalPts / totalCredits;
        sb.append("GPA: ").append(String.format("%.2f", gpa));
        return sb.toString();
    }
}


