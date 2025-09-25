package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Semester;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.TranscriptService;
import edu.ccrm.service.impl.CourseServiceImpl;
import edu.ccrm.service.impl.EnrollmentServiceImpl;
import edu.ccrm.service.impl.StudentServiceImpl;
import edu.ccrm.service.impl.TranscriptServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppConfig.getInstance().load();
        DataStore.getInstance();

        StudentService studentService = new StudentServiceImpl();
        CourseService courseService = new CourseServiceImpl();
        EnrollmentService enrollmentService = new EnrollmentServiceImpl();
        TranscriptService transcriptService = new TranscriptServiceImpl();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        CliScreens.manageStudents(scanner, studentService, transcriptService);
                        break;
                    case "2":
                        CliScreens.manageCourses(scanner, courseService);
                        break;
                    case "3":
                        CliScreens.manageEnrollment(scanner, studentService, courseService, enrollmentService);
                        break;
                    case "4":
                        CliScreens.fileOperations(scanner);
                        break;
                    case "5":
                        CliScreens.reports(scanner, transcriptService);
                        break;
                    case "6":
                        printPlatformNote();
                        break;
                    case "0":
                        running = false; // break out
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                        continue; // demonstrate continue
                }
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n=== Campus Course & Records Manager (CCRM) ===");
        System.out.println("1) Manage Students");
        System.out.println("2) Manage Courses");
        System.out.println("3) Enrollment & Grades");
        System.out.println("4) Import/Export & Backup");
        System.out.println("5) Reports");
        System.out.println("6) Java Platform Note");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static void printPlatformNote() {
        System.out.println("Java SE vs ME vs EE: SE is standard/core libraries; ME is for constrained devices; EE/Jakarta adds enterprise APIs.");
        System.out.println("Current Semester enum sample: " + Semester.FALL);
    }
}

package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.exceptions.DuplicateEnrollmentException;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;
import edu.ccrm.io.BackupService;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.TranscriptService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        System.out.println("CCRM starting. Data Dir: " + config.getDataDirectory());

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(20);
        TranscriptService transcriptService = new TranscriptService();
        ImportExportService ioService = new ImportExportService(studentService, courseService);
        BackupService backupService = new BackupService();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nMenu: 1) Students 2) Courses 3) Enrollments 4) Import/Export 5) Backup 6) Exit");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("Add student: id,regNo,fullName,email");
                    String sLine = scanner.nextLine();
                    String[] sp = sLine.split(",");
                    if (sp.length >= 4) {
                        studentService.add(new Student(sp[0].trim(), sp[1].trim(), sp[2].trim(), sp[3].trim()));
                        System.out.println("Student added. Total: " + studentService.list().size());
                    }
                    break;
                case "2":
                    System.out.println("Add course: code,title,credits,dept,semester,instructorName");
                    String cLine = scanner.nextLine();
                    String[] cp = cLine.split(",");
                    if (cp.length >= 6) {
                        Instructor inst = new Instructor("I-" + cp[0].trim(), cp[5].trim(), cp[5].trim().toLowerCase().replace(" ", ".") + "@example.edu", cp[3].trim());
                        courseService.add(new Course.Builder()
                                .code(cp[0].trim()).title(cp[1].trim()).credits(Integer.parseInt(cp[2].trim()))
                                .department(cp[3].trim()).semester(Semester.valueOf(cp[4].trim().toUpperCase()))
                                .instructor(inst).build());
                        System.out.println("Course added. Total: " + courseService.list().size());
                    }
                    break;
                case "3":
                    System.out.println("Enroll: regNo,courseCode,semester (SPRING/SUMMER/FALL)");
                    String eLine = scanner.nextLine();
                    String[] ep = eLine.split(",");
                    if (ep.length >= 3) {
                        studentService.findByRegNo(ep[0].trim()).ifPresent(stu ->
                                courseService.findByCode(ep[1].trim()).ifPresent(c -> {
                                    try {
                                        enrollmentService.enroll(stu, c, Semester.valueOf(ep[2].trim().toUpperCase()));
                                        System.out.println("Enrolled.");
                                    } catch (DuplicateEnrollmentException | MaxCreditLimitExceededException ex) {
                                        System.out.println("Error: " + ex.getMessage());
                                    }
                                }));
                    }
                    System.out.println("Transcript for regNo:");
                    String tr = scanner.nextLine();
                    studentService.findByRegNo(tr.trim()).ifPresent(s -> System.out.println(transcriptService.printTranscript(s)));
                    break;
                case "4":
                    try {
                        Path data = config.getDataDirectory();
                        ioService.exportStudents(data.resolve("students.csv"));
                        ioService.exportCourses(data.resolve("courses.csv"));
                        System.out.println("Exported to data folder.");
                    } catch (IOException ex) {
                        System.out.println("IO Error: " + ex.getMessage());
                    }
                    break;
                case "5":
                    try {
                        Path exported = config.getDataDirectory();
                        Path backup = backupService.backupDirectory(exported, config.getBackupsDirectory(), config.getBackupTimestampFormatter());
                        long size = backupService.computeTotalSizeRecursive(backup);
                        System.out.println("Backup created at: " + backup + ", size: " + size + " bytes");
                    } catch (IOException ex) {
                        System.out.println("Backup Error: " + ex.getMessage());
                    }
                    break;
                case "6":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye");
    }
}


