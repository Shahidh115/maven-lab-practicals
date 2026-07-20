package com.university.lab03;

/**
 * Task 03: Multiple Classes
 * 
 * Demonstrates instantiation and interaction with multiple custom Java classes
 * compiled together by Apache Maven.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Main {

    /**
     * Entry point method.
     * 
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("=== Multiple Classes & Object Instantiation ===");

        // Construct Student objects
        Student student1 = new Student("SE-2024-001", "Alice Smith", "Software Engineering", 3.85);
        Student student2 = new Student("IT-2024-042", "Bob Johnson", "Information Technology", 3.60);

        // Display object details
        System.out.println(student1);
        System.out.println(student2);

        // Update student state via setter
        student2.setGpa(3.75);
        System.out.println("Updated Bob's GPA: " + student2.getGpa());
        System.out.println("Updated Object: " + student2);
    }
}
