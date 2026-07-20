# Task 08 - Maven Plugins

## 1. Problem Statement
Configure and explain two essential Maven plugins in `pom.xml`: `maven-compiler-plugin` and `maven-surefire-plugin`.

## 2. Learning Objective
- Understand Maven's plugin-based architecture (lifecycles are composed of plugin goals).
- Explicitly configure target Java version (Java 17) and compiler flags via `maven-compiler-plugin`.
- Configure unit test discovery patterns and execution parameters via `maven-surefire-plugin`.

## 3. Plugin Descriptions
- **`maven-compiler-plugin`**: Responsible for compiling the source code of the project. It binds to the `compile` and `test-compile` phases. It allows setting Java target runtime versions, source levels, and encoding parameters.
- **`maven-surefire-plugin`**: Executes unit tests during the `test` phase of the build lifecycle. Generates reports in XML and TXT format under `target/surefire-reports/`.

## 4. Folder Structure
```
Task08-Plugins
│
├── pom.xml
└── src
    ├── main
    │   └── java
    │       └── com
    │           └── university
    │               └── lab08
    │                   └── Main.java
    └── test
        └── java
            └── com
                └── university
                    └── lab08
                        └── MainTest.java
```

## 5. Build & Execution Instructions
```bash
# Compile using maven-compiler-plugin
mvn compile

# Execute tests using maven-surefire-plugin
mvn test
```

## 6. Expected Console Output
```text
[INFO] --- compiler:3.11.0:compile (default-compile) @ Task08-Plugins ---
[INFO] Compiling 1 source file to ...\Task08-Plugins\target\classes

[INFO] --- surefire:3.2.5:test (default-test) @ Task08-Plugins ---
[INFO] Running com.university.lab08.MainTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.038 s
```
