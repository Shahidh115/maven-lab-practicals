# Task 11 - Student Management Console Application

## 1. Problem Statement
Build an interactive, menu-driven CLI application for managing student records (`Student.java`, `StudentService.java`, `Main.java`). Implement options to Add, View, Search, and Delete students, backing data structures with Java `ArrayList`.

## 2. Learning Objective
- Create modular architecture separating model (`Student`), business logic (`StudentService`), and presentation UI (`Main`).
- Use Scanner and `switch-case` pattern to construct console menus.
- Handle user input validations and memory storage operations.

## 3. Folder Structure
```
Task11-StudentManagementConsole
│
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── university
                    └── lab11
                        ├── Main.java
                        ├── Student.java
                        └── StudentService.java
```

## 4. Build & Execution Instructions
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.university.lab11.Main"
```

## 5. Expected Console Output
```text
==========================================
   STUDENT MANAGEMENT CONSOLE SYSTEM
==========================================
 1. Add Student
 2. View All Students
 3. Search Student by ID
 4. Delete Student
 5. Exit
==========================================
Select an option (1-5): 2

--- Registered Students ---
ID: S101       | Name: Emma Watson          | Email: emma@univ.edu             | GPA: 3.92
ID: S102       | Name: David Miller         | Email: david@univ.edu            | GPA: 3.45
```
