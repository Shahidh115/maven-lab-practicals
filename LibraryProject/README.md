# Task 10 - Library Project

## 1. Problem Statement
Design an Object-Oriented Java application consisting of `Book`, `Library`, and `Main` classes built using Apache Maven. `Library` encapsulates a collection of `Book` instances and provides API methods to insert books, search by title, and display the catalog.

## 2. Learning Objective
- Apply composition and encapsulation principles in multi-class Maven architectures.
- Work with Java Collections (`List<Book>`, `ArrayList`) and Modern Java features (`Optional<T>`, Streams API).

## 3. Folder Structure
```
Task10-LibraryProject
│
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── university
                    └── lab10
                        ├── Book.java
                        ├── Library.java
                        └── Main.java
```

## 4. Build & Execution Instructions
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.university.lab10.Main"
```

## 5. Expected Console Output
```text
=== University Library Management ===
Added: Effective Java
Added: Head First Design Patterns
Added: Clean Code

=== Catalog for: Central University Campus Library ===
Book [ISBN: 978-0134685991 | Title: Effective Java               | Author: Joshua Bloch    | Price: $45.99]
Book [ISBN: 978-0596009205 | Title: Head First Design Patterns   | Author: Eric Freeman    | Price: $39.50]
Book [ISBN: 978-0132350884 | Title: Clean Code                   | Author: Robert C. Martin | Price: $42.10]

Searching for book title: 'Clean Code'...
Book Found! -> Book [ISBN: 978-0132350884 | Title: Clean Code                   | Author: Robert C. Martin | Price: $42.10]
```
