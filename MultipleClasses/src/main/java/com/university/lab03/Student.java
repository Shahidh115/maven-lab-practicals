package com.university.lab03;

/**
 * Model class representing a Student entity.
 * Demonstrates encapsulation, getters, setters, and constructor usage.
 * 
 * @author Student
 * @version 1.0.0
 */
public class Student {

    private String studentId;
    private String name;
    private String program;
    private double gpa;

    /**
     * Parameterized Constructor.
     * 
     * @param studentId Unique student identifier
     * @param name Full name of the student
     * @param program Academic program
     * @param gpa Grade Point Average
     */
    public Student(String studentId, String name, String program, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.program = program;
        this.gpa = gpa;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("Student [ID: %s, Name: %s, Program: %s, GPA: %.2f]",
                studentId, name, program, gpa);
    }
}
