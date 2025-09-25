package edu.ccrm.service;

public interface TranscriptService {
    String printTranscript(long studentId);
}

package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;

import java.util.List;

public class TranscriptService {

    public double computeGPA(Student student) {
        List<Enrollment> es = student.getEnrollments();
        int totalCredits = es.stream().mapToInt(e -> e.getCourse().getCredits()).sum();
        if (totalCredits == 0) return 0.0;
        int weighted = es.stream()
                .filter(e -> e.getGrade() != null)
                .mapToInt(e -> e.getGrade().getPoints() * e.getCourse().getCredits())
                .sum();
        return weighted / (double) totalCredits;
    }

    public String printTranscript(Student student) {
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript for ").append(student.getFullName()).append(" (RegNo: ").append(student.getRegNo()).append(")\n");
        for (Enrollment e : student.getEnrollments()) {
            sb.append(e.toString()).append('\n');
        }
        sb.append("GPA: ").append(String.format("%.2f", computeGPA(student)));
        return sb.toString();
    }
}


