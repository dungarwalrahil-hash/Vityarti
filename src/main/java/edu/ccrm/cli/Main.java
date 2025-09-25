package edu.ccrm.cli;

import java.util.Scanner;

import edu.ccrm.config.AppConfig;

public class Main {
    public static void main(String[] args) {
        AppConfig config = AppConfig.getInstance();
        config.initialize();

        System.out.println("Campus Course & Records Manager (CCRM)");
        System.out.println("Java SE vs ME vs EE: Java SE is the standard platform for desktop/server apps; Java ME targets constrained devices; Java EE (Jakarta EE) extends SE with enterprise APIs.");

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println();
                System.out.println("Main Menu");
                System.out.println("1. Manage Students");
                System.out.println("2. Manage Courses");
                System.out.println("3. Enrollment & Grades");
                System.out.println("4. Import/Export Data");
                System.out.println("5. Backup & Utilities");
                System.out.println("6. Reports");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine();
                switch (choice) {
                    case "1":
                        System.out.println("[TODO] Students workflow");
                        break;
                    case "2":
                        System.out.println("[TODO] Courses workflow");
                        break;
                    case "3":
                        System.out.println("[TODO] Enrollment & Grades workflow");
                        break;
                    case "4":
                        System.out.println("[TODO] Import/Export workflow");
                        break;
                    case "5":
                        System.out.println("[TODO] Backup & Utilities workflow");
                        break;
                    case "6":
                        System.out.println("[TODO] Reports workflow");
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                        break;
                }
            }
        }

        System.out.println("Goodbye!");
    }
}


