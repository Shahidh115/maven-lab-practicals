# Task 04 - Logging

## 1. Problem Statement
Integrate an industry-standard logging abstraction (`SLF4J`) and logging implementation (`Logback`) into a Java Maven application. Demonstrate logging at `INFO`, `WARN`, and `ERROR` severity levels.

## 2. Learning Objective
- Replace basic `System.out.println` statements with enterprise logging tools.
- Configure logging levels, formats, and output destinations via `logback.xml` in `src/main/resources`.

## 3. Folder Structure
```
Task04-Logging
│
├── pom.xml
└── src
    └── main
        ├── java
        │   └── com
        │       └── university
        │           └── lab04
        │               └── Main.java
        └── resources
            └── logback.xml
```

## 4. Build & Execution Instructions
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.university.lab04.Main"
```

## 5. Expected Console Output
```text
22:45:00.123 [main] INFO  com.university.lab04.Main - Application starting... Initializing log components.
22:45:00.126 [main] WARN  com.university.lab04.Main - Storage warning: Available storage is low (15% left).
22:45:00.130 [main] ERROR com.university.lab04.Main - Failed to connect to database endpoint!
java.lang.RuntimeException: Connection timed out after 5000ms
	at com.university.lab04.Main.performDatabaseOperation(Main.java:38)
...
22:45:00.132 [main] INFO  com.university.lab04.Main - Application execution finished successfully.
```
