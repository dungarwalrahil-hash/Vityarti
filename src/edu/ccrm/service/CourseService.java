package edu.ccrm.service;

import edu.ccrm.domain.Course;

import java.util.List;

public interface CourseService {
    void addCourse(Course course);
    List<Course> listCourses();
    List<Course> searchByInstructor(String instructor);
    void deactivate(String courseCode);
}

package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import edu.ccrm.interfaces.Searchable;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CourseService implements Searchable<Course> {
    private final Map<String, Course> codeToCourse = new HashMap<>();

    public Course add(Course course) {
        codeToCourse.put(course.getCode(), course);
        return course;
    }

    public List<Course> list() {
        return new ArrayList<>(codeToCourse.values());
    }

    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(codeToCourse.get(code));
    }

    public List<Course> filterByDepartment(String dept) {
        return list().stream().filter(c -> c.getDepartment().equalsIgnoreCase(dept)).collect(Collectors.toList());
    }

    public List<Course> filterBySemester(Semester semester) {
        return list().stream().filter(c -> c.getSemester() == semester).collect(Collectors.toList());
    }

    @Override
    public Collection<Course> all() {
        return codeToCourse.values();
    }
}


