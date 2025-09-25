package edu.ccrm.cli;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Student;
import edu.ccrm.domain.Semester;
import edu.ccrm.service.CourseService;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.TranscriptService;

import java.util.List;
import java.util.Scanner;

final class CliScreens {
    private CliScreens() {}

    static void manageStudents(Scanner scanner, StudentService studentService, TranscriptService transcriptService) {
        System.out.println("Students: 1) Add 2) List 3) Update Name 4) Deactivate 5) Transcript 0) Back");
        String c = scanner.nextLine().trim();
        switch (c) {
            case "1":
                System.out.print("RegNo: ");
                String reg = scanner.nextLine();
                System.out.print("Full Name: ");
                String name = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                Student s = studentService.addStudent(reg, name, email);
                System.out.println("Added: " + s);
                break;
            case "2":
                studentService.listStudents().forEach(System.out::println);
                break;
            case "3":
                System.out.print("Student ID: ");
                long id = Long.parseLong(scanner.nextLine());
                System.out.print("New Name: ");
                String newName = scanner.nextLine();
                studentService.updateStudentName(id, newName);
                System.out.println("Updated.");
                break;
            case "4":
                System.out.print("Student ID: ");
                long did = Long.parseLong(scanner.nextLine());
                studentService.deactivate(did);
                System.out.println("Deactivated.");
                break;
            case "5":
                System.out.print("Student ID: ");
                long tid = Long.parseLong(scanner.nextLine());
                System.out.println(transcriptService.printTranscript(tid));
                break;
            default:
                break;
        }
    }

    static void manageCourses(Scanner scanner, CourseService courseService) {
        System.out.println("Courses: 1) Add 2) List 3) Search by Instructor 4) Deactivate 0) Back");
        String c = scanner.nextLine().trim();
        switch (c) {
            case "1":
                System.out.print("Code: ");
                String code = scanner.nextLine();
                System.out.print("Title: ");
                String title = scanner.nextLine();
                System.out.print("Credits: ");
                int credits = Integer.parseInt(scanner.nextLine());
                System.out.print("Instructor: ");
                String instr = scanner.nextLine();
                System.out.print("Semester (SPRING/SUMMER/FALL): ");
                Semester sem = Semester.valueOf(scanner.nextLine().trim().toUpperCase());
                System.out.print("Department: ");
                String dept = scanner.nextLine();
                Course course = Course.builder()
                        .code(code)
                        .title(title)
                        .credits(credits)
                        .instructor(instr)
                        .semester(sem)
                        .department(dept)
                        .build();
                courseService.addCourse(course);
                System.out.println("Added: " + course);
                break;
            case "2":
                courseService.listCourses().forEach(System.out::println);
                break;
            case "3":
                System.out.print("Instructor: ");
                String i = scanner.nextLine();
                List<Course> byI = courseService.searchByInstructor(i);
                byI.forEach(System.out::println);
                break;
            case "4":
                System.out.print("Course Code: ");
                String cc = scanner.nextLine();
                courseService.deactivate(cc);
                System.out.println("Deactivated.");
                break;
            default:
                break;
        }
    }

    static void manageEnrollment(Scanner scanner, StudentService studentService, CourseService courseService, EnrollmentService enrollmentService) {
        System.out.println("Enrollment: 1) Enroll 2) Unenroll 3) Record Grade 0) Back");
        String c = scanner.nextLine().trim();
        switch (c) {
            case "1":
                System.out.print("Student ID: ");
                long sid = Long.parseLong(scanner.nextLine());
                System.out.print("Course Code: ");
                String code = scanner.nextLine();
                try {
                    enrollmentService.enroll(sid, code);
                    System.out.println("Enrolled.");
                } catch (edu.ccrm.exceptions.MaxCreditLimitExceededException ex) {
                    System.out.println("Error: " + ex.getMessage());
                } catch (RuntimeException ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
                break;
            case "2":
                System.out.print("Student ID: ");
                long usid = Long.parseLong(scanner.nextLine());
                System.out.print("Course Code: ");
                String ucode = scanner.nextLine();
                enrollmentService.unenroll(usid, ucode);
                System.out.println("Unenrolled.");
                break;
            case "3":
                System.out.print("Student ID: ");
                long rsid = Long.parseLong(scanner.nextLine());
                System.out.print("Course Code: ");
                String rcode = scanner.nextLine();
                System.out.print("Marks (0-100): ");
                double marks = Double.parseDouble(scanner.nextLine());
                enrollmentService.recordMarks(rsid, rcode, marks);
                System.out.println("Recorded.");
                break;
            default:
                break;
        }
    }

    static void fileOperations(Scanner scanner) {
        System.out.println("File Ops: 1) Import Courses CSV 2) Export Snapshot 3) Backup 0) Back");
        String c = scanner.nextLine().trim();
        try {
            edu.ccrm.io.ImportExportService io = new edu.ccrm.io.ImportExportService();
            edu.ccrm.io.BackupService backup = new edu.ccrm.io.BackupService();
            switch (c) {
                case "1":
                    System.out.print("CSV Path: ");
                    java.nio.file.Path p = java.nio.file.Path.of(scanner.nextLine());
                    io.importCoursesCsv(p);
                    System.out.println("Imported.");
                    break;
                case "2":
                    io.exportSnapshot();
                    System.out.println("Exported snapshot to data folder.");
                    break;
                case "3":
                    java.nio.file.Path dest = backup.backupExportFolder();
                    System.out.println("Backed up to: " + dest);
                    System.out.println("Backup size: " + edu.ccrm.util.RecursionUtils.totalSize(dest) + " bytes");
                    break;
                default:
                    break;
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    static void reports(Scanner scanner, TranscriptService transcriptService) {
        System.out.println("Reports: 1) GPA Distribution 0) Back");
        scanner.nextLine(); // Placeholder for report
    }
}


