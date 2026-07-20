package com.university.lab11;

/**
 * Model class representing a Student entity in the management system.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Student {

    private String id;
    private String name;
    private String email;
    private double gpa;

    /**
     * Parameterized Constructor.
     * 
     * @param id Student ID
     * @param name Student Name
     * @param email Student Email
     * @param gpa Student GPA
     */
    public Student(String id, String name, String email, double gpa) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("ID: %-10s | Name: %-20s | Email: %-25s | GPA: %.2f", id, name, email, gpa);
    }
}
