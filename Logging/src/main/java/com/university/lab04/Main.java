package com.university.lab04;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Task 04: Logging
 * 
 * Demonstrates application logging using the SLF4J facade backed by Logback.
 * Outputs INFO, WARN, and ERROR level messages.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    /**
     * Entry point method demonstrating logging levels.
     * 
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        logger.info("Application starting... Initializing log components.");

        // Simulate application warning condition
        int remainingStorage = 15;
        if (remainingStorage < 20) {
            logger.warn("Storage warning: Available storage is low ({}% left).", remainingStorage);
        }

        // Simulate exception handling with ERROR level log
        try {
            performDatabaseOperation();
        } catch (RuntimeException ex) {
            logger.error("Failed to connect to database endpoint!", ex);
        }

        logger.info("Application execution finished successfully.");
    }

    private static void performDatabaseOperation() {
        throw new RuntimeException("Connection timed out after 5000ms");
    }
}
