-- Day 20: Joins and Aggregations
-- Run database_setup.sql before this file.

USE day20_database;

-- 1. INNER JOIN: only matching student and department records.
SELECT s.student_name, d.department_name
FROM students s
INNER JOIN departments d
    ON s.department_id = d.department_id;

-- 2. LEFT JOIN: all students, including those without a department.
SELECT s.student_name, d.department_name
FROM students s
LEFT JOIN departments d
    ON s.department_id = d.department_id;

-- 3. RIGHT JOIN: all departments, including those without students.
SELECT s.student_name, d.department_name
FROM students s
RIGHT JOIN departments d
    ON s.department_id = d.department_id;

-- 4. FULL OUTER JOIN equivalent in MySQL.
-- MySQL has no direct FULL OUTER JOIN syntax.
-- UNION combines the results of LEFT JOIN and RIGHT JOIN.
SELECT s.student_name, d.department_name
FROM students s
LEFT JOIN departments d
    ON s.department_id = d.department_id

UNION

SELECT s.student_name, d.department_name
FROM students s
RIGHT JOIN departments d
    ON s.department_id = d.department_id;

-- 5. Display each student with their course and marks.
SELECT s.student_name, c.course_name, e.marks
FROM enrollments e
INNER JOIN students s ON e.student_id = s.student_id
INNER JOIN courses c ON e.course_id = c.course_id;

-- 6. COUNT: number of students in each department.
SELECT d.department_name, COUNT(s.student_id) AS student_count
FROM departments d
LEFT JOIN students s
    ON d.department_id = s.department_id
GROUP BY d.department_id, d.department_name;

-- 7. SUM: total course fees for enrolled courses.
SELECT SUM(c.fee) AS total_enrolled_course_fees
FROM enrollments e
INNER JOIN courses c ON e.course_id = c.course_id;

-- 8. AVG: average marks for each course.
SELECT c.course_name, AVG(e.marks) AS average_marks
FROM courses c
INNER JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;

-- 9. HAVING: show courses whose average mark is above 80.
SELECT c.course_name, AVG(e.marks) AS average_marks
FROM courses c
INNER JOIN enrollments e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING AVG(e.marks) > 80;
