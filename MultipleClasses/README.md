# Task 03 - Multiple Classes

## 1. Problem Statement
Create a multi-class Java project within Maven. Implement a `Student` entity class with attributes (`studentId`, `name`, `program`, `gpa`), encapsulated accessors/mutators, and constructor initialization. Instantiate and manipulate `Student` objects from `Main.java`.

## 2. Learning Objective
- Compile multiple Java files inside the same package using standard Maven compilation workflow.
- Apply Object-Oriented Principles (Encapsulation, Constructor-based Object Creation, overriding `toString()`).

## 3. Folder Structure
```
Task03-MultipleClasses
│
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── university
                    └── lab03
                        ├── Main.java
                        └── Student.java
```

## 4. Build & Execution Instructions
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.university.lab03.Main"
```

## 5. Expected Console Output
```text
=== Multiple Classes & Object Instantiation ===
Student [ID: SE-2024-001, Name: Alice Smith, Program: Software Engineering, GPA: 3.85]
Student [ID: IT-2024-042, Name: Bob Johnson, Program: Information Technology, GPA: 3.60]
Updated Bob's GPA: 3.75
Updated Object: Student [ID: IT-2024-042, Name: Bob Johnson, Program: Information Technology, GPA: 3.75]
```
