package edu.ccrm.service.api;

import java.util.List;
import java.util.Optional;

import edu.ccrm.domain.Student;

public interface StudentService {
    Student add(Student student);
    List<Student> list();
    Optional<Student> findByRegNo(String regNo);
    void deactivate(String regNo);
}


