# Task 06 - Packaging

## 1. Problem Statement
Configure Maven to assemble compiled Java code into an executable JAR artifact. Configure the manifest file to point to `com.university.lab06.Main` as the entry point class. Demonstrate running the packaged JAR using the `java -jar` command.

## 2. Learning Objective
- Understand the `package` lifecycle phase.
- Use `maven-jar-plugin` to configure `Manifest.mf` with `Main-Class` entry.
- Execute Java applications outside of Maven using the standalone JAR.

## 3. Explanation of `mvn package`
The `mvn package` command takes compiled Java bytecode from `target/classes` and bundles it into a distributable format defined in `<packaging>` (e.g., `jar`, `war`, `ear`). It executes all pre-requisite build phases in sequence: `validate` -> `compile` -> `test` -> `package`.

## 4. Folder Structure
```
Task06-Packaging
│
├── pom.xml
└── src
    └── main
        └── java
            └── com
                └── university
                    └── lab06
                        └── Main.java
```

## 5. Build & Execution Instructions
```bash
# Clean previous builds and generate executable JAR in target/ directory
mvn clean package

# Run the generated executable JAR file
java -jar target/Task06-Packaging-1.0.0.jar
```

## 6. Expected Console Output
```text
[INFO] --- jar:3.3.0:jar (default-jar) @ Task06-Packaging ---
[INFO] Building jar: ...\Task06-Packaging\target\Task06-Packaging-1.0.0.jar
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------

$ java -jar target/Task06-Packaging-1.0.0.jar
=================================================
 Executable JAR Application Running Successfully!
 Packaging Artifact: Task06-Packaging-1.0.0.jar
=================================================
```
