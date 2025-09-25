package edu.ccrm.service.impl;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.service.CourseService;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class CourseServiceImpl implements CourseService {
    private final DataStore store = DataStore.getInstance();

    @Override
    public void addCourse(Course course) {
        store.courses().put(course.getCode(), course);
    }

    @Override
    public List<Course> listCourses() {
        return new ArrayList<>(store.courses().values());
    }

    @Override
    public List<Course> searchByInstructor(String instructor) {
        String q = instructor.toLowerCase(Locale.ROOT);
        return store.courses().values().stream()
                .filter(Course::isActive)
                .filter(c -> c.getInstructor() != null && c.getInstructor().toLowerCase(Locale.ROOT).contains(q))
                .collect(Collectors.toList());
    }

    @Override
    public void deactivate(String courseCode) {
        Course c = store.courses().get(courseCode);
        if (c != null) c.deactivate();
    }
}


