
-- ==========================================
-- STUDENT DATABASE MANAGEMENT SYSTEM
-- Database Setup Script
-- ==========================================

CREATE DATABASE IF NOT EXISTS studentdb;

USE studentdb;

-- Create Students Table
CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    grade_year INT NOT NULL,
    student_id VARCHAR(10) UNIQUE NOT NULL,
    tuition_balance INT DEFAULT 0
);

-- Create Enrollments Table
CREATE TABLE IF NOT EXISTS enrollments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id VARCHAR(10),
    course_name VARCHAR(50),
    FOREIGN KEY (student_id)
    REFERENCES students(student_id)
    ON DELETE CASCADE,
    UNIQUE (student_id, course_name)
);

-- Insert Sample Student Records
INSERT INTO students
(first_name, last_name, grade_year, student_id, tuition_balance)
VALUES
('Aarav', 'Sharma', 2, 'STU001', 4600),
('Priya', 'Verma', 1, 'STU002', 3000),
('Rahul', 'Patel', 3, 'STU003', 0),
('Ananya', 'Singh', 2, 'STU004', 4500),
('Aditi', 'Mishra', 1, '55625', 0);

-- Insert Sample Enrollment Records
INSERT INTO enrollments (student_id, course_name)
VALUES
('STU001', 'Mathematics 101'),
('STU001', 'Computer Science 101'),
('STU001', 'English 101'),
('STU002', 'English 101'),
('STU003', 'Chemistry 101'),
('STU004', 'History 101');

-- Display Student Records
SELECT * FROM students;

-- Display Enrollment Records
SELECT * FROM enrollments;
