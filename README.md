
# Student Database Management System using JDBC

## 1. Project Overview

The Student Database Management System is a console-based Java application developed using Core Java, JDBC, and MySQL.

The system helps manage student records, tuition payments, tuition balances, and course enrollments. It stores all student information permanently in a MySQL database.

## 2. Objectives

- To maintain student records efficiently.
- To generate unique 5-digit student IDs.
- To view student details and enrollment status.
- To manage tuition payments and outstanding balances.
- To allow students to enroll in additional courses.
- To store and retrieve information using MySQL.

## 3. Technologies Used

- Java (JDK 17)
- JDBC (Java Database Connectivity)
- MySQL 8.0
- MySQL Connector/J
- Visual Studio Code

## 4. Main Features

1. View All Students
2. View Individual Student Status
3. View Tuition Balance
4. Pay Tuition
5. Enroll in Additional Courses
6. Add New Student
7. Automatic Unique 5-Digit Student ID Generation

## 5. Course Details

The system provides the following courses:

- History 101
- Mathematics 101
- English 101
- Chemistry 101
- Computer Science 101

Tuition fee per additional course: $600.

## 6. Database Structure

Database Name: studentdb

### Students Table

Stores:
- Student database ID
- First name
- Last name
- Grade year
- Unique student ID
- Tuition balance

### Enrollments Table

Stores:
- Enrollment ID
- Student ID
- Course name

The enrollments table uses a foreign key to connect each enrollment with its student record.

## 7. Project Folder Structure

StudentDatabaseManagement/
- .vscode/
- lib/
- src/
  - DBConnection.java
  - Student.java
  - StudentDatabaseApp.java
- database.sql
- README.md

## 8. How to Run the Project

1. Install JDK 17 and MySQL Server.
2. Open MySQL Workbench.
3. Execute the database.sql script in a fresh database setup.
4. Open the project folder in Visual Studio Code.
5. Configure the MySQL username and password in DBConnection.java.
6. Ensure MySQL Connector/J is available in the project's lib folder.
7. Run StudentDatabaseApp.java.
8. Use the console menu to perform different operations.

## 9. Conclusion

The Student Database Management System provides a simple and efficient way to manage student information using Java and MySQL.

JDBC enables communication between the Java application and the MySQL database, ensuring that student records, payments, and course enrollment information are stored and retrieved reliably.
