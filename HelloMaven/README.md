# Task 01 - Hello Maven

## 1. Problem Statement
Create a minimal, standard Apache Maven project in Java. The project must compile using Maven standard directory layout and output `Hello Maven!` to the system console when executed.

## 2. Learning Objective
- Understand the Standard Directory Layout of Apache Maven (`src/main/java`, `src/test/java`, `pom.xml`).
- Learn the role of `pom.xml` (Project Object Model) in configuring Java versions and build properties.
- Compile and run a basic Maven project using standard CLI commands.

## 3. Standard Maven Directory Layout
```
Task01-HelloMaven
│
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── university
                    └── lab01
                        └── Main.java
```

## 4. Source Files
- `pom.xml`: Project Object Model definition specifying Java 17 configuration.
- `src/main/java/com/university/lab01/Main.java`: Java application entry point.

## 5. Build & Execution Instructions
Open terminal in the `Task01-HelloMaven` directory:

```bash
# Compile source code
mvn compile

# Execute using Maven Exec Plugin
mvn exec:java -Dexec.mainClass="com.university.lab01.Main"
```

## 6. Expected Console Output
```text
Hello Maven!
```
