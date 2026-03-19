# Complaint Management System

A simple, console-based Complaint Management System developed in Java using JDBC, Maven, and MySQL. It allows for the management of customers, agents, departments, complaints, resolutions, and feedback.

## 📋 Requirements

Before getting started, make sure you have the following installed on your local machine:
- **Java Development Kit (JDK):** Version 8 or higher
- **Maven:** Installed and added to your system's `PATH`
- **MySQL Server:** Running locally (Default port `3306`)

---

## 🛠️ Setup & Installation

### 1. Database Configuration
1. Open your MySQL client (e.g., MySQL Workbench, terminal, or phpMyAdmin).
2. Execute the provided `schema.sql` script to create the `complaint_system` database and its necessary tables:
   ```sql
   source /absolute/path/to/project/schema.sql;
   ```
   *Note: Alternatively, you can copy the contents of `schema.sql` and execute them directly in your SQL editor.*

3. Update the database credentials in the codebase:
   Open `src/main/java/com/examly/util/DbConnectionUtil.java` and verify that `USERNAME` and `PASSWORD` match your MySQL setup:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/complaint_system";
   private static final String USERNAME = "root";   // Replace with your MySQL username
   private static final String PASSWORD = "root";   // Replace with your MySQL password
   ```

### 2. Build the Project
Open your command prompt or terminal, navigate to the root directory of this project, and run the following Maven command to build and install dependencies:
```bash
mvn clean install
```
*(This command will compile your Java classes, resolve MySQL connections, and execute any unit tests present.)*

---

## 🚀 How to Run the Project

After successfully building the project, use the following Maven command to start the application:

```bash
mvn exec:java "-Dexec.mainClass=com.examly.MainModule"
```

Once running, you will be presented with the interactive command-line interface:
```text
=== Complaint Management System ===
Choose an option:
1. Register Customer
2. Add Agent
3. Add Department
4. File Complaint
5. View All Complaints
6. View Complaints by Customer
7. Update Complaint Status
8. Add Resolution
9. View Resolutions by Complaint
10. Add Feedback
11. View All Agents
12. View All Departments
13. Exit
Enter choice: 
```
