package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import edu.ccrm.service.impl.CourseServiceImpl;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ImportExportService {
    private final DataStore store = DataStore.getInstance();

    public void importCoursesCsv(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        var courseService = new CourseServiceImpl();
        for (String line : lines) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] parts = line.split(",");
            if (parts.length < 6) continue;
            Course c = Course.builder()
                    .code(parts[0].trim())
                    .title(parts[1].trim())
                    .credits(Integer.parseInt(parts[2].trim()))
                    .instructor(parts[3].trim())
                    .semester(Semester.valueOf(parts[4].trim().toUpperCase()))
                    .department(parts[5].trim())
                    .build();
            courseService.addCourse(c);
        }
    }

    public void exportSnapshot() throws IOException {
        Path dir = AppConfig.getInstance().getDataFolder();
        Files.createDirectories(dir);
        Path courses = dir.resolve("courses.txt");
        var list = store.courses().values().stream().map(Object::toString).toList();
        Files.write(courses, list, StandardCharsets.UTF_8);
    }
}

package edu.ccrm.io;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Semester;
import edu.ccrm.domain.Student;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.StudentService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class ImportExportService {
    private final StudentService studentService;
    private final CourseService courseService;

    public ImportExportService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // CSV: id,regNo,fullName,email
    public void importStudents(Path csv) throws IOException {
        List<String> lines = Files.readAllLines(csv, StandardCharsets.UTF_8);
        for (String line : lines) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] parts = line.split(",");
            if (parts.length < 4) continue;
            Student s = new Student(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim());
            studentService.add(s);
        }
    }

    // CSV: code,title,credits,dept,semester,instructorName
    public void importCourses(Path csv) throws IOException {
        List<String> lines = Files.readAllLines(csv, StandardCharsets.UTF_8);
        for (String line : lines) {
            if (line.isBlank() || line.startsWith("#")) continue;
            String[] p = line.split(",");
            if (p.length < 6) continue;
            Instructor inst = new Instructor("I-" + p[0].trim(), p[5].trim(), p[5].trim().toLowerCase().replace(" ", ".") + "@example.edu", p[3].trim());
            Course c = new Course.Builder()
                    .code(p[0].trim())
                    .title(p[1].trim())
                    .credits(Integer.parseInt(p[2].trim()))
                    .department(p[3].trim())
                    .semester(Semester.valueOf(p[4].trim().toUpperCase()))
                    .instructor(inst)
                    .build();
            courseService.add(c);
        }
    }

    public void exportStudents(Path file) throws IOException {
        List<String> rows = studentService.list().stream()
                .map(s -> String.join(",", s.getId(), s.getRegNo(), s.getFullName(), s.getEmail()))
                .collect(Collectors.toList());
        Files.write(file, rows, StandardCharsets.UTF_8);
    }

    public void exportCourses(Path file) throws IOException {
        List<String> rows = courseService.list().stream()
                .map(c -> String.join(",",
                        c.getCode(), c.getTitle(), String.valueOf(c.getCredits()), c.getDepartment(), c.getSemester().name(),
                        c.getInstructor() != null ? c.getInstructor().getFullName() : ""))
                .collect(Collectors.toList());
        Files.write(file, rows, StandardCharsets.UTF_8);
    }
}


