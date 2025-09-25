package edu.ccrm.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import edu.ccrm.domain.Student;
import edu.ccrm.service.api.StudentService;

public class InMemoryStudentService implements StudentService {
    private final ConcurrentHashMap<String, Student> regNoToStudent = new ConcurrentHashMap<>();

    @Override
    public Student add(Student student) {
        regNoToStudent.put(student.getRegNo(), student);
        return student;
    }

    @Override
    public List<Student> list() {
        return new ArrayList<>(regNoToStudent.values());
    }

    @Override
    public Optional<Student> findByRegNo(String regNo) {
        return Optional.ofNullable(regNoToStudent.get(regNo));
    }

    @Override
    public void deactivate(String regNo) {
        findByRegNo(regNo).ifPresent(s -> s.setStatus(Student.Status.INACTIVE));
    }
}


