# Assessment 2 – Online Course Enrollment and Analytics Management System

## Objective
Create a relational SQL database to manage students, courses, enrollments, and payments, then run queries for enrollment and revenue analysis.

## Database
- MySQL 8.0+
- Database name: `online_course_management`
- Storage engine: InnoDB

## Files
- `Assessment2.sql` – Database creation, constraints, sample data, queries, view, index, and transaction examples.
- `README.md` – Setup and task overview.
- `Output.txt` – Expected result summary for the sample data.

## Tables
1. `Student` – Student details; email is unique.
2. `Course` – Course details and non-negative course fee.
3. `Enrollment` – Student-course registrations with foreign keys, valid status check, and unique student/course pair.
4. `Payment` – Payment details with a foreign key, non-negative amount, and valid payment status check.

## Requirements covered
- Creates all four tables with primary keys, foreign keys, UNIQUE and CHECK constraints.
- Inserts 10 students, 5 courses, 15 enrollments, and 15 corresponding payment records.
- Demonstrates WHERE, BETWEEN, INNER JOIN, LEFT JOIN, GROUP BY, COUNT, HAVING, and SUM.
- Creates a view named `student_course_payment_view`.
- Creates an index on `Enrollment(student_id)`.
- Demonstrates both ROLLBACK and COMMIT in transactions.
- Finds enrolled students whose payment is pending, failed, or missing.

## How to run
1. Open MySQL Workbench or a MySQL 8.0+ command-line client.
2. Open `Assessment2.sql`.
3. Execute the complete script from top to bottom.
4. Review the result grids produced by each SELECT statement.

The script creates and drops tables with the same names inside the dedicated `online_course_management` database. Do not run it in a database containing tables you need to keep.

## Notes
- Sample records are fictional.
- The fee range in the BETWEEN query includes both Rs. 5,000 and Rs. 20,000.
- The payment report treats every status other than Successful (including Pending, Failed, or no payment row) as payment not completed.
- The unique constraint on (student_id, course_id) prevents the same student from enrolling in the same course more than once.
