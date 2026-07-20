package com.university.lab02;

import org.apache.commons.lang3.StringUtils;

/**
 * Task 02: Maven Dependencies
 * 
 * Demonstrates how to include third-party dependencies from Maven Central
 * and utilize Apache Commons Lang utility functions.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Main {

    /**
     * Main method demonstrating StringUtils methods.
     * 
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        String originalText = "maven dependency management";

        // Demonstrate StringUtils.capitalize()
        String capitalizedText = StringUtils.capitalize(originalText);

        // Demonstrate StringUtils.reverse()
        String reversedText = StringUtils.reverse(originalText);

        System.out.println("=== Maven Dependencies Demonstration ===");
        System.out.println("Original String   : " + originalText);
        System.out.println("Capitalized String: " + capitalizedText);
        System.out.println("Reversed String   : " + reversedText);
    }
}
