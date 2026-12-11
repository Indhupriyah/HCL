-- Day 22: AI Integration - Generate and Validate SQL Queries
-- MySQL 8.0+

CREATE DATABASE IF NOT EXISTS day22_ai_sql;
USE day22_ai_sql;

DROP TABLE IF EXISTS enrollments;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS departments;

CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL
);

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50) NOT NULL,
    department_id INT,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    marks DECIMAL(5,2),
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);

INSERT INTO departments VALUES
(1, 'CSE'),
(2, 'IT'),
(3, 'ECE');

INSERT INTO students VALUES
(101, 'Arun', 1),
(102, 'Bala', 1),
(103, 'Charan', 2),
(104, 'Divya', 2),
(105, 'Esha', 3);

INSERT INTO enrollments VALUES
(201, 101, 85.00),
(202, 101, 90.00),
(203, 102, 75.00),
(204, 103, 80.00),
(205, 104, 95.00),
(206, 105, 70.00);

-- Example AI-assisted requirement:
-- Display each department, number of enrolled students and average marks.
-- COUNT(DISTINCT student_id) avoids counting a student more than once
-- if that student has multiple enrollment records.

SELECT
    d.department_name,
    COUNT(DISTINCT s.student_id) AS student_count,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM departments d
INNER JOIN students s
    ON d.department_id = s.department_id
INNER JOIN enrollments e
    ON s.student_id = e.student_id
GROUP BY d.department_id, d.department_name
ORDER BY d.department_id;

-- Validation 1: Count students in each department without joining
-- the enrollments table. This helps check the student count.
SELECT
    d.department_name,
    COUNT(s.student_id) AS total_students
FROM departments d
LEFT JOIN students s
    ON d.department_id = s.department_id
GROUP BY d.department_id, d.department_name
ORDER BY d.department_id;

-- Validation 2: Check for enrollment records without a matching student.
-- The foreign key should prevent such records in this schema.
SELECT e.enrollment_id, e.student_id
FROM enrollments e
LEFT JOIN students s
    ON e.student_id = s.student_id
WHERE s.student_id IS NULL;

-- Validation 3: Inspect the joined rows used for the aggregation.
SELECT
    d.department_name,
    s.student_name,
    e.enrollment_id,
    e.marks
FROM departments d
INNER JOIN students s
    ON d.department_id = s.department_id
INNER JOIN enrollments e
    ON s.student_id = e.student_id
ORDER BY d.department_id, s.student_id, e.enrollment_id;
