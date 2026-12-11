-- Assignment 5: SQL and Database
-- DBMS: MySQL 8.0+
-- Run this script in MySQL Workbench or the MySQL command line.

CREATE DATABASE IF NOT EXISTS assignment5_test_db;
USE assignment5_test_db;

-- 1. Create tables with primary keys and foreign-key relationships.

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    marks DECIMAL(5,2),
    CONSTRAINT fk_enrollment_student
        FOREIGN KEY (student_id) REFERENCES Student(student_id),
    CONSTRAINT fk_enrollment_course
        FOREIGN KEY (course_id) REFERENCES Course(course_id),
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id),
    CONSTRAINT chk_enrollment_marks CHECK (marks IS NULL OR (marks BETWEEN 0 AND 100))
) ENGINE=InnoDB;

-- 2. Insert at least 10 students and 5 courses.

INSERT INTO Student (student_id, student_name, department, email) VALUES
(1, 'Aarav Kumar', 'CSE', 'aarav@example.com'),
(2, 'Bhavya Ravi', 'IT', 'bhavya@example.com'),
(3, 'Charan Raj', 'ECE', 'charan@example.com'),
(4, 'Deepa S', 'CSE', 'deepa@example.com'),
(5, 'Ezhil M', 'IT', 'ezhil@example.com'),
(6, 'Farhan Ali', 'CSE', 'farhan@example.com'),
(7, 'Gowri P', 'EEE', 'gowri@example.com'),
(8, 'Hari Prasad', 'ECE', 'hari@example.com'),
(9, 'Ishita R', 'IT', 'ishita@example.com'),
(10, 'Jeeva K', 'MECH', 'jeeva@example.com');

INSERT INTO Course (course_id, course_name, category, course_fee) VALUES
(101, 'Java Programming', 'Programming', 12000.00),
(102, 'Database Management', 'Database', 8500.00),
(103, 'Web Development', 'Development', 18000.00),
(104, 'Data Analytics', 'Analytics', 20000.00),
(105, 'Computer Networks', 'Networking', 4500.00);

-- Sample enrollments. Marks are used for the AVG course-wise report.
INSERT INTO Enrollment
(enrollment_id, student_id, course_id, enrollment_date, marks) VALUES
(1001, 1, 101, '2026-01-10', 88),
(1002, 1, 102, '2026-01-12', 91),
(1003, 2, 101, '2026-01-11', 76),
(1004, 2, 103, '2026-01-15', 82),
(1005, 3, 102, '2026-01-13', 69),
(1006, 3, 104, '2026-01-17', 73),
(1007, 4, 101, '2026-01-14', 95),
(1008, 4, 103, '2026-01-18', 89),
(1009, 5, 102, '2026-01-16', 84),
(1010, 5, 105, '2026-01-20', 78),
(1011, 6, 101, '2026-01-19', 80),
(1012, 6, 104, '2026-01-22', 86),
(1013, 7, 105, '2026-01-21', 71),
(1014, 8, 103, '2026-01-23', 92),
(1015, 9, 104, '2026-01-25', 90);

-- 3. SELECT queries using WHERE, IN, BETWEEN and LIKE.

-- WHERE: students from the CSE department.
SELECT * FROM Student
WHERE department = 'CSE';

-- IN: students from any of the listed departments.
SELECT * FROM Student
WHERE department IN ('CSE', 'IT');

-- BETWEEN: courses with fees from 5,000 to 20,000 (inclusive).
SELECT * FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

-- LIKE: student names that begin with 'A'.
SELECT * FROM Student
WHERE student_name LIKE 'A%';

-- 4. INNER JOIN and LEFT JOIN.

-- INNER JOIN: show only students who have enrolled in a course.
SELECT s.student_id, s.student_name, c.course_name, e.enrollment_date
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;

-- LEFT JOIN: show every student, including students without enrollments.
SELECT s.student_id, s.student_name, c.course_name
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
LEFT JOIN Course c ON e.course_id = c.course_id
ORDER BY s.student_id, c.course_id;

-- 5. Course-wise report using GROUP BY, HAVING, COUNT and AVG.
-- COUNT shows the number of enrollments; AVG calculates average marks.
SELECT
    c.course_id,
    c.course_name,
    COUNT(e.enrollment_id) AS total_students,
    ROUND(AVG(e.marks), 2) AS average_marks
FROM Course c
LEFT JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) >= 2
ORDER BY total_students DESC, c.course_name;

-- 6. Transaction demonstration in this separate test database.
-- ROLLBACK: insert a temporary student, then undo the insertion.
START TRANSACTION;
INSERT INTO Student (student_id, student_name, department, email)
VALUES (999, 'Temporary Student', 'TEST', 'temporary@example.com');
SELECT * FROM Student WHERE student_id = 999;
ROLLBACK;

-- Confirm that the rolled-back record is not present.
SELECT * FROM Student WHERE student_id = 999;

-- COMMIT: insert a valid test student and permanently save the insertion.
START TRANSACTION;
INSERT INTO Student (student_id, student_name, department, email)
VALUES (11, 'Kavin S', 'CSE', 'kavin@example.com');
COMMIT;

-- Confirm that the committed record is present.
SELECT * FROM Student WHERE student_id = 11;
