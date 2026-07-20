package com.university.lab08;

/**
 * Task 08: Plugins
 * 
 * Demonstrates plugin configuration verification.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Main {

    /**
     * Compute square of an integer.
     * 
     * @param number Input integer
     * @return Square of number
     */
    public int square(int number) {
        return number * number;
    }

    /**
     * Entry point method.
     * 
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        Main app = new Main();
        int val = 8;
        System.out.println("=== Maven Plugin Demonstration ===");
        System.out.println("Square of " + val + " is: " + app.square(val));
    }
}
