# Maven Lab Practicals 🚀

A comprehensive collection of Java and Maven practical lab exercises demonstrating fundamental to advanced Apache Maven concepts, project structuring, dependency management, plugin configurations, and console applications.

---

## 📁 Repository Structure

| Directory | Description |
| :--- | :--- |
| 🔹 [`HelloMaven`](./HelloMaven) | Basic Maven project initialization, standard directory structure, and execution. |
| 🔹 [`Dependencies`](./Dependencies) | Managing external dependencies, transitive dependencies, and scope in Maven. |
| 🔹 [`Logging`](./Logging) | Integrating logging frameworks (SLF4J/Logback) with Maven build pipelines. |
| 🔹 [`MultipleClasses`](./MultipleClasses) | Multi-class Java application organization and compilation using Maven. |
| 🔹 [`Packaging`](./Packaging) | Packaging Maven applications into executable JAR files with custom Manifest configurations. |
| 🔹 [`Plugins`](./Plugins) | Configuring Maven build plugins (`maven-compiler-plugin`, `maven-jar-plugin`, `maven-surefire-plugin`). |
| 🔹 [`LibraryProject`](./LibraryProject) | Designing re-usable Java library packages with Maven. |
| 🔹 [`StudentManagementConsole`](./StudentManagementConsole) | Full console-based Student Management System built using Maven. |

---

## 🛠️ Requirements & Tools

- **Java JDK**: 11 or higher (JDK 17+ recommended)
- **Apache Maven**: 3.6+
- **Git**: Latest version

---

## 🚀 How to Run any Lab Practical

Navigate into any specific practical folder and use Maven commands:

```bash
# Navigate to desired practical directory
cd HelloMaven

# Compile the project
mvn clean compile

# Test the project
mvn test

# Package the project into JAR
mvn clean package

# Run the packaged executable JAR (if applicable)
java -jar target/<jar-filename>.jar
```

---

## 👨‍💻 Author

- **Shahidh** - [Shahidh115](https://github.com/Shahidh115)
