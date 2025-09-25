package edu.ccrm.service.impl;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Student;
import edu.ccrm.service.StudentService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final DataStore store = DataStore.getInstance();

    @Override
    public Student addStudent(String regNo, String fullName, String email) {
        long id = store.nextId();
        Student s = new Student(id, regNo, fullName, email);
        store.students().put(id, s);
        return s;
    }

    @Override
    public List<Student> listStudents() {
        List<Student> list = new ArrayList<>(store.students().values());
        list.sort(Comparator.comparing(Student::getRegNo));
        return list;
    }

    @Override
    public void updateStudentName(long id, String newName) {
        Student s = store.students().get(id);
        if (s != null) s.setFullName(newName);
    }

    @Override
    public void deactivate(long id) {
        Student s = store.students().get(id);
        if (s != null) s.setStatus(Student.Status.INACTIVE);
    }
}


