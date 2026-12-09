-- Day 19: Relational Database Concepts
-- MySQL

CREATE DATABASE IF NOT EXISTS day19_database;
USE day19_database;

-- One department can have many students.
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

-- A student can enrol in many courses, and a course can have many students.
-- The composite primary key prevents duplicate enrolments.
CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL
);

CREATE TABLE enrollments (
    student_id INT,
    course_id INT,
    enrolled_on DATE NOT NULL,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

INSERT INTO departments VALUES
(1, 'Information Science'),
(2, 'Computer Science');

INSERT INTO students VALUES
(101, 'Anu', 'anu@example.com', 1),
(102, 'Ravi', 'ravi@example.com', 2),
(103, 'Meena', 'meena@example.com', 1);

INSERT INTO courses VALUES
(201, 'Java'),
(202, 'Database Management');

INSERT INTO enrollments VALUES
(101, 201, '2026-12-01'),
(101, 202, '2026-12-02'),
(102, 201, '2026-12-03');

-- View the student and department relationship.
SELECT
    s.student_id,
    s.student_name,
    d.department_name
FROM students s
LEFT JOIN departments d
    ON s.department_id = d.department_id;

-- View student course enrolments.
SELECT
    s.student_name,
    c.course_name,
    e.enrolled_on
FROM enrollments e
JOIN students s ON e.student_id = s.student_id
JOIN courses c ON e.course_id = c.course_id;
