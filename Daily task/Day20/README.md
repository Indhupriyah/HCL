# Day 20 - Joins, Aggregations, Views, Indexing and Constraints

## Topics Covered

### 1. Joins
- INNER JOIN
- LEFT JOIN
- RIGHT JOIN
- FULL OUTER JOIN concept

### 2. Aggregations
- GROUP BY
- HAVING
- COUNT()
- SUM()
- AVG()

### 3. Views, Indexing and Constraints
- Views
- Indexes
- Foreign keys
- UNIQUE and CHECK constraints
- ON DELETE CASCADE

## What I Learned

Joins combine related rows from two or more tables.

- **INNER JOIN:** Returns rows with matching values in both tables.
- **LEFT JOIN:** Returns every row from the left table and matching rows from the right table.
- **RIGHT JOIN:** Returns every row from the right table and matching rows from the left table.
- **FULL OUTER JOIN:** Returns matched and unmatched rows from both tables. MySQL does not provide a direct FULL OUTER JOIN keyword, so it can be emulated using a LEFT JOIN and a RIGHT JOIN combined with UNION.

Aggregate functions calculate values from a group of rows:
- COUNT() counts rows.
- SUM() calculates a total.
- AVG() calculates an average.
- GROUP BY creates groups.
- HAVING filters groups after aggregation.

A **view** is a saved SELECT query. An **index** can improve data retrieval speed, but it also uses storage and can add overhead to INSERT, UPDATE and DELETE operations.

Constraints protect data integrity:
- FOREIGN KEY maintains relationships.
- UNIQUE prevents duplicate values.
- CHECK validates a condition.
- ON DELETE CASCADE deletes related child rows when the parent row is deleted.

## Practical Files

1. Run `database_setup.sql` first to create the database and sample tables.
2. Run `joins_aggregations.sql` to practise joins and aggregate functions.
3. Run `views_indexes_constraints.sql` to practise views, indexes and constraints.

## How to Run

Open MySQL Workbench or the MySQL command line and execute the SQL files in the order listed above.

Note: MySQL 8.0.16 or later is recommended for enforced CHECK constraints.

## Conclusion

I practised combining related tables, grouping records, calculating aggregate values, creating views and indexes, and applying constraints to maintain database consistency.
