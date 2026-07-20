package com.university.lab11;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Task 11: Student Management Console Application
 * 
 * Provides an interactive menu system for managing student records.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Main {

    private static final StudentService service = new StudentService();
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Console Application Entry Point.
     * 
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        // Pre-populate sample records for testing
        seedSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Select an option (1-5): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> handleAddStudent();
                case "2" -> handleViewStudents();
                case "3" -> handleSearchStudent();
                case "4" -> handleDeleteStudent();
                case "5" -> {
                    System.out.println("Exiting Student Management Application. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid selection! Please enter a number between 1 and 5.\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println("==========================================");
        System.out.println("   STUDENT MANAGEMENT CONSOLE SYSTEM");
        System.out.println("==========================================");
        System.out.println(" 1. Add Student");
        System.out.println(" 2. View All Students");
        System.out.println(" 3. Search Student by ID");
        System.out.println(" 4. Delete Student");
        System.out.println(" 5. Exit");
        System.out.println("==========================================");
    }

    private static void handleAddStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Email Address: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter GPA (0.0 - 4.0): ");
        
        try {
            double gpa = Double.parseDouble(scanner.nextLine().trim());
            Student student = new Student(id, name, email, gpa);
            if (service.addStudent(student)) {
                System.out.println("SUCCESS: Student record added successfully!\n");
            } else {
                System.out.println("ERROR: Student ID already exists!\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid GPA format! Please enter a valid number.\n");
        }
    }

    private static void handleViewStudents() {
        System.out.println("\n--- Registered Students ---");
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found in memory.\n");
            return;
        }
        students.forEach(System::println);
        System.out.println();
    }

    private static void handleSearchStudent() {
        System.out.println("\n--- Search Student ---");
        System.out.print("Enter Student ID to Search: ");
        String id = scanner.nextLine().trim();
        Optional<Student> result = service.findStudentById(id);

        if (result.isPresent()) {
            System.out.println("Record Found:");
            System.out.println(result.get() + "\n");
        } else {
            System.out.println("ERROR: No student found with ID: " + id + "\n");
        }
    }

    private static void handleDeleteStudent() {
        System.out.println("\n--- Delete Student ---");
        System.out.print("Enter Student ID to Delete: ");
        String id = scanner.nextLine().trim();

        if (service.deleteStudent(id)) {
            System.out.println("SUCCESS: Student record deleted successfully!\n");
        } else {
            System.out.println("ERROR: Cannot delete. Student ID not found!\n");
        }
    }

    private static void seedSampleData() {
        service.addStudent(new Student("S101", "Emma Watson", "emma@univ.edu", 3.92));
        service.addStudent(new Student("S102", "David Miller", "david@univ.edu", 3.45));
    }
}
