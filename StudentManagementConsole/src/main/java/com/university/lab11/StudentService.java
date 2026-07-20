package com.university.lab11;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class performing in-memory CRUD operations using ArrayList.
 * 
 * @author Student
 * @version 1.0.0
 */
public class StudentService {

    private final List<Student> students;

    /**
     * Default constructor initializing storage list.
     */
    public StudentService() {
        this.students = new ArrayList<>();
    }

    /**
     * Adds a new student if student ID does not already exist.
     * 
     * @param student Student object
     * @return true if added successfully, false if duplicate ID
     */
    public boolean addStudent(Student student) {
        if (findStudentById(student.getId()).isPresent()) {
            return false;
        }
        return students.add(student);
    }

    /**
     * Retrieve all registered students.
     * 
     * @return List of students
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Search student by unique ID.
     * 
     * @param id Student ID
     * @return Optional containing student if found
     */
    public Optional<Student> findStudentById(String id) {
        return students.stream()
                .filter(s -> s.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    /**
     * Delete student by unique ID.
     * 
     * @param id Student ID
     * @return true if deleted, false if not found
     */
    public boolean deleteStudent(String id) {
        Optional<Student> target = findStudentById(id);
        if (target.isPresent()) {
            students.remove(target.get());
            return true;
        }
        return false;
    }
}
