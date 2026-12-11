# Assignment 5 – SQL and Database

## Objective
Design a simple student course-enrollment database using MySQL and practise table relationships, filtering, joins, aggregate functions and transactions.

## Files
- `Assignment5.sql` – complete SQL script with table creation, sample data and queries.
- `README.md` – assignment overview and execution steps.
- `Output.txt` – expected results from the sample data.

## Database design
The script creates a separate database named `assignment5_test_db` with three tables:

1. **Student** – stores student details. `student_id` is the primary key.
2. **Course** – stores course details. `course_id` is the primary key.
3. **Enrollment** – connects students and courses. It has its own primary key and foreign keys referencing Student and Course. A unique constraint prevents the same student from enrolling in the same course twice.

The Enrollment table also stores marks so that the course-wise report can calculate average marks.

## Requirements covered
- Inserts 10 students, 5 courses and 15 enrollments.
- Uses `WHERE`, `IN`, `BETWEEN` and `LIKE`.
- Uses `INNER JOIN` to show students with enrollments.
- Uses `LEFT JOIN` to include students even when they have no enrollment.
- Uses `GROUP BY`, `HAVING`, `COUNT` and `AVG` for the course-wise report.
- Demonstrates `ROLLBACK` and `COMMIT` using test records.

## How to run
1. Open MySQL Workbench and connect to your local MySQL server.
2. Open `Assignment5.sql`.
3. Execute the script from top to bottom.
4. Check the result grids after each SELECT statement.

The script creates and uses a separate test database named `assignment5_test_db`; it does not modify the database from another assignment.

## Transaction note
The temporary student with ID 999 is inserted and then removed using `ROLLBACK`. Student ID 11 is inserted in a separate transaction and saved using `COMMIT`. The script uses InnoDB tables because transaction support is required. In MySQL, table-creation statements are generally auto-committed, so the transaction demonstration is performed on INSERT operations rather than CREATE TABLE statements.
