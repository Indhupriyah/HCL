-- Day 19: CRUD Operations and SELECT Filters
-- Run relational_database.sql before running this file.

USE day19_database;

-- CREATE: create a table.
CREATE TABLE IF NOT EXISTS practice_students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    age INT,
    city VARCHAR(100)
);

-- INSERT: add records.
INSERT INTO practice_students (student_id, student_name, age, city)
VALUES
(1, 'Anu', 20, 'Erode'),
(2, 'Ravi', 21, 'Coimbatore'),
(3, 'Meena', 19, 'Erode'),
(4, 'Kumar', 22, 'Salem');

-- READ: retrieve all records.
SELECT * FROM practice_students;

-- WHERE: retrieve records that match a condition.
SELECT * FROM practice_students
WHERE age >= 20;

-- IN: match any value in the given list.
SELECT * FROM practice_students
WHERE city IN ('Erode', 'Salem');

-- BETWEEN: match values within an inclusive range.
SELECT * FROM practice_students
WHERE age BETWEEN 19 AND 21;

-- LIKE: search using a pattern.
-- Names beginning with A.
SELECT * FROM practice_students
WHERE student_name LIKE 'A%';

-- UPDATE: change a record.
UPDATE practice_students
SET city = 'Tiruppur'
WHERE student_id = 4;

SELECT * FROM practice_students
WHERE student_id = 4;

-- DELETE: remove a selected record.
DELETE FROM practice_students
WHERE student_id = 3;

SELECT * FROM practice_students;
