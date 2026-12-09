-- Day 20: Views, Indexing and Constraints
-- Run database_setup.sql before this file.

USE day20_database;

-- 1. VIEW: save a SELECT query as a reusable virtual table.
CREATE OR REPLACE VIEW student_department_view AS
SELECT s.student_id, s.student_name, d.department_name
FROM students s
LEFT JOIN departments d
    ON s.department_id = d.department_id;

-- Read from the view.
SELECT * FROM student_department_view;

-- 2. INDEX: create an index to help search students by name.
CREATE INDEX idx_student_name
ON students(student_name);

-- Unique indexes also enforce uniqueness.
-- email already has a UNIQUE constraint in the setup table.

-- 3. FOREIGN KEY, UNIQUE, CHECK and ON DELETE CASCADE.
CREATE TABLE clubs (
    club_id INT PRIMARY KEY,
    club_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE club_members (
    member_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    club_id INT NOT NULL,
    age INT NOT NULL,
    CONSTRAINT uq_student_club UNIQUE (student_id, club_id),
    CONSTRAINT chk_member_age CHECK (age >= 16),
    CONSTRAINT fk_member_student
        FOREIGN KEY (student_id)
        REFERENCES students(student_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_member_club
        FOREIGN KEY (club_id)
        REFERENCES clubs(club_id)
        ON DELETE CASCADE
);

INSERT INTO clubs VALUES
(1, 'Coding Club'),
(2, 'Database Club');

INSERT INTO club_members VALUES
(1, 101, 1, 20),
(2, 102, 1, 21),
(3, 103, 2, 19);

SELECT * FROM club_members;

-- 4. Demonstrate cascading delete.
-- Deleting student 103 also deletes their club_members row.
DELETE FROM students
WHERE student_id = 103;

SELECT * FROM club_members;

-- 5. View indexes defined on the students table.
SHOW INDEX FROM students;

-- 6. Remove the example index if required.
-- DROP INDEX idx_student_name ON students;
