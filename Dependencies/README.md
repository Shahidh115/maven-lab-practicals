# Task 02 - Maven Dependencies

## 1. Problem Statement
Configure Maven to automatically resolve and manage third-party external dependencies from the Maven Central Repository. Use `Apache Commons Lang` (`org.apache.commons:commons-lang3`) to perform string manipulation operations: capitalization and reversal.

## 2. Learning Objective
- Declare external artifacts inside `<dependencies>` tag in `pom.xml`.
- Understand coordinate system: `groupId`, `artifactId`, and `version`.
- Import and utilize external library classes in Java applications.

## 3. Folder Structure
```
Task02-Dependencies
│
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── university
                    └── lab02
                        └── Main.java
```

## 4. Build & Execution Instructions
```bash
# Download dependencies and compile code
mvn compile

# Execute using Maven Exec Plugin
mvn exec:java -Dexec.mainClass="com.university.lab02.Main"
```

## 5. Expected Console Output
```text
=== Maven Dependencies Demonstration ===
Original String   : maven dependency management
Capitalized String: Maven dependency management
Reversed String   : tnemeganam ycnedneped nevam
```
