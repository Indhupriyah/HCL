-- Assessment 2: Online Course Enrollment and Analytics Management System
-- Database: MySQL 8.0+

CREATE DATABASE IF NOT EXISTS online_course_management;
USE online_course_management;

-- Drop tables in child-to-parent order so this script can be rerun.
DROP VIEW IF EXISTS student_course_payment_view;
DROP TABLE IF EXISTS Payment;
DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    admission_date DATE NOT NULL
) ENGINE = InnoDB;

CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL,
    CONSTRAINT chk_course_fee CHECK (course_fee >= 0)
) ENGINE = InnoDB;

CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT fk_enrollment_student FOREIGN KEY (student_id)
        REFERENCES Student(student_id),
    CONSTRAINT fk_enrollment_course FOREIGN KEY (course_id)
        REFERENCES Course(course_id),
    CONSTRAINT chk_enrollment_status CHECK
        (status IN ('Enrolled', 'Completed', 'Cancelled')),
    CONSTRAINT uq_student_course UNIQUE (student_id, course_id)
) ENGINE = InnoDB;

CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_status VARCHAR(20) NOT NULL,
    CONSTRAINT fk_payment_enrollment FOREIGN KEY (enrollment_id)
        REFERENCES Enrollment(enrollment_id),
    CONSTRAINT chk_payment_amount CHECK (amount >= 0),
    CONSTRAINT chk_payment_status CHECK
        (payment_status IN ('Successful', 'Pending', 'Failed'))
) ENGINE = InnoDB;

-- 1. Student records (10)
INSERT INTO Student VALUES
(1, 'Aarav Kumar', 'CSE', 'aarav@example.com', '2024-06-10'),
(2, 'Bhavya Ravi', 'IT', 'bhavya@example.com', '2024-06-11'),
(3, 'Charan Raj', 'ECE', 'charan@example.com', '2024-06-12'),
(4, 'Deepa S', 'CSE', 'deepa@example.com', '2024-06-13'),
(5, 'Ezhil M', 'EEE', 'ezhil@example.com', '2024-06-14'),
(6, 'Farhan Ali', 'IT', 'farhan@example.com', '2024-06-15'),
(7, 'Gowri P', 'CSE', 'gowri@example.com', '2024-06-16'),
(8, 'Hari Prasad', 'MECH', 'hari@example.com', '2024-06-17'),
(9, 'Ishita N', 'ECE', 'ishita@example.com', '2024-06-18'),
(10, 'Jeeva K', 'IT', 'jeeva@example.com', '2024-06-19');

-- 2. Course records (5)
INSERT INTO Course VALUES
(201, 'Java Programming', 'Programming', 12000.00),
(202, 'Database Management Systems', 'Database', 8500.00),
(203, 'Web Development', 'Programming', 18000.00),
(204, 'Data Analytics', 'Analytics', 20000.00),
(205, 'Computer Networks', 'Networking', 4500.00);

-- 3. Enrollment records (15)
INSERT INTO Enrollment VALUES
(301, 1, 201, '2025-01-05', 'Enrolled'),
(302, 1, 202, '2025-01-07', 'Completed'),
(303, 2, 201, '2025-01-08', 'Enrolled'),
(304, 2, 203, '2025-01-10', 'Enrolled'),
(305, 3, 202, '2025-01-11', 'Completed'),
(306, 3, 204, '2025-01-12', 'Enrolled'),
(307, 4, 201, '2025-01-13', 'Completed'),
(308, 4, 203, '2025-01-14', 'Enrolled'),
(309, 5, 202, '2025-01-15', 'Enrolled'),
(310, 5, 205, '2025-01-16', 'Enrolled'),
(311, 6, 201, '2025-01-17', 'Enrolled'),
(312, 6, 204, '2025-01-18', 'Enrolled'),
(313, 7, 203, '2025-01-19', 'Completed'),
(314, 8, 205, '2025-01-20', 'Enrolled'),
(315, 9, 202, '2025-01-21', 'Enrolled');

-- 4. Corresponding payment records (one for each enrollment)
INSERT INTO Payment VALUES
(401, 301, 12000.00, '2025-01-05', 'Successful'),
(402, 302, 8500.00, '2025-01-07', 'Successful'),
(403, 303, 12000.00, '2025-01-08', 'Pending'),
(404, 304, 18000.00, '2025-01-10', 'Successful'),
(405, 305, 8500.00, '2025-01-11', 'Successful'),
(406, 306, 20000.00, '2025-01-12', 'Failed'),
(407, 307, 12000.00, '2025-01-13', 'Successful'),
(408, 308, 18000.00, '2025-01-14', 'Pending'),
(409, 309, 8500.00, '2025-01-15', 'Successful'),
(410, 310, 4500.00, '2025-01-16', 'Successful'),
(411, 311, 12000.00, '2025-01-17', 'Failed'),
(412, 312, 20000.00, '2025-01-18', 'Successful'),
(413, 313, 18000.00, '2025-01-19', 'Successful'),
(414, 314, 4500.00, '2025-01-20', 'Pending'),
(415, 315, 8500.00, '2025-01-21', 'Successful');

-- Task 3: Students from a particular department.
SELECT *
FROM Student
WHERE department = 'CSE';

-- Task 4: Courses with fees between Rs. 5,000 and Rs. 20,000 (inclusive).
SELECT *
FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

-- Task 5: Students enrolled in more than one course.
SELECT s.student_id, s.student_name, COUNT(e.course_id) AS course_count
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(e.course_id) > 1;

-- Task 6: All students, including students without an enrollment.
SELECT s.student_id, s.student_name, e.enrollment_id, e.status
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
ORDER BY s.student_id;

-- Task 7: Course-wise enrollment count.
SELECT c.course_id, c.course_name, COUNT(e.enrollment_id) AS enrollment_count
FROM Course c
LEFT JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
ORDER BY enrollment_count DESC;

-- Task 8: Courses with more than three enrollments.
SELECT c.course_id, c.course_name, COUNT(e.enrollment_id) AS enrollment_count
FROM Course c
INNER JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

-- Task 9: Total revenue from successful payments only.
SELECT SUM(amount) AS total_successful_revenue
FROM Payment
WHERE payment_status = 'Successful';

-- Task 10: View showing student, course, enrollment date and payment status.
CREATE VIEW student_course_payment_view AS
SELECT s.student_name, c.course_name, e.enrollment_date, p.payment_status
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
LEFT JOIN Payment p ON e.enrollment_id = p.enrollment_id;

SELECT * FROM student_course_payment_view;

-- Task 11: Index to speed up searches by student_id in Enrollment.
CREATE INDEX idx_enrollment_student_id ON Enrollment(student_id);

-- Task 12A: ROLLBACK example. This temporary student must not be saved.
START TRANSACTION;
INSERT INTO Student VALUES
(999, 'Temporary Student', 'TEST', 'temporary@example.com', '2025-02-01');
ROLLBACK;

-- Verify that the temporary record was rolled back (expected: 0).
SELECT COUNT(*) AS rolled_back_record_count
FROM Student
WHERE student_id = 999;

-- Task 12B: COMMIT example. This additional valid student is saved.
START TRANSACTION;
INSERT INTO Student VALUES
(11, 'Kavin S', 'CSE', 'kavin@example.com', '2025-02-02');
COMMIT;

-- Verify that the committed record exists (expected: 1).
SELECT COUNT(*) AS committed_record_count
FROM Student
WHERE student_id = 11;

-- Task 13: Students who enrolled but have not completed payment.
SELECT s.student_id, s.student_name, c.course_name,
       e.enrollment_id, p.payment_status
FROM Student s
INNER JOIN Enrollment e ON s.student_id = e.student_id
INNER JOIN Course c ON e.course_id = c.course_id
LEFT JOIN Payment p ON e.enrollment_id = p.enrollment_id
WHERE p.payment_id IS NULL
   OR p.payment_status <> 'Successful'
ORDER BY s.student_id;
