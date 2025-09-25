package edu.ccrm.config;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public final class DataStore {
    private static final DataStore INSTANCE = new DataStore();

    private final Map<Long, Student> idToStudent = new HashMap<>();
    private final Map<String, Course> codeToCourse = new HashMap<>();
    private final Map<String, Enrollment> keyToEnrollment = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1000);

    private DataStore() {}

    public static DataStore getInstance() {
        return INSTANCE;
    }

    public long nextId() { return idGenerator.incrementAndGet(); }

    public Map<Long, Student> students() { return idToStudent; }
    public Map<String, Course> courses() { return codeToCourse; }
    public Map<String, Enrollment> enrollments() { return keyToEnrollment; }
}


