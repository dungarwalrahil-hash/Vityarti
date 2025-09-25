package edu.ccrm.service;

import edu.ccrm.domain.Student;

import java.util.List;

public interface StudentService {
    Student addStudent(String regNo, String fullName, String email);
    List<Student> listStudents();
    void updateStudentName(long id, String newName);
    void deactivate(long id);
}

package edu.ccrm.service;

import edu.ccrm.domain.Student;
import edu.ccrm.interfaces.Searchable;

import java.util.*;

public class StudentService implements Searchable<Student> {
    private final Map<String, Student> idToStudent = new HashMap<>();
    private final Map<String, Student> regNoToStudent = new HashMap<>();

    public Student add(Student student) {
        idToStudent.put(student.getId(), student);
        regNoToStudent.put(student.getRegNo(), student);
        return student;
    }

    public Optional<Student> findById(String id) {
        return Optional.ofNullable(idToStudent.get(id));
    }

    public Optional<Student> findByRegNo(String reg) {
        return Optional.ofNullable(regNoToStudent.get(reg));
    }

    public List<Student> list() {
        return new ArrayList<>(idToStudent.values());
    }

    @Override
    public Collection<Student> all() {
        return idToStudent.values();
    }
}


