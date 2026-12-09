-- Day 20: Database Setup
-- Run this file first.

CREATE DATABASE IF NOT EXISTS day20_database;
USE day20_database;

CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    department_id INT,
    FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);

CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    fee DECIMAL(10, 2) NOT NULL
);

CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    marks INT,
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO departments VALUES
(1, 'Information Science'),
(2, 'Computer Science'),
(3, 'Electronics');

INSERT INTO students VALUES
(101, 'Anu', 'anu@example.com', 1),
(102, 'Ravi', 'ravi@example.com', 2),
(103, 'Meena', 'meena@example.com', 1),
(104, 'Kumar', 'kumar@example.com', NULL);

INSERT INTO courses VALUES
(201, 'Java', 5000.00),
(202, 'SQL', 4000.00),
(203, 'Python', 4500.00),
(204, 'Web Development', 6000.00);

INSERT INTO enrollments VALUES
(1, 101, 201, 85),
(2, 101, 202, 90),
(3, 102, 201, 72),
(4, 103, 203, 88);

-- Note: Kumar has no department and Web Development has no enrolment.
-- These records help demonstrate outer joins.
