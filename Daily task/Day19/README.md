# Day 19 - SQL and Database

## Topics Covered

### 1. Relational Database Concepts
- Tables, rows and columns
- Primary keys and foreign keys
- Relationships between tables
- Normalization: 1NF, 2NF and 3NF
- When to use an RDBMS

### 2. CRUD Operations
- CREATE TABLE
- INSERT
- UPDATE
- DELETE

### 3. SELECT Queries
- WHERE
- IN
- BETWEEN
- LIKE

## What I Learned

A relational database stores data in tables. Tables can be connected using keys.

- **Primary key:** Uniquely identifies each row in a table.
- **Foreign key:** Connects a row to a related row in another table.
- **One-to-many relationship:** One department can have many students.
- **Normalization:** Organizes data to reduce duplication and avoid update problems.

### Normalization

- **1NF:** Each column contains atomic values; there are no repeating groups.
- **2NF:** The table is in 1NF and every non-key column depends on the whole candidate key.
- **3NF:** The table is in 2NF and non-key columns do not depend transitively on a key.

An RDBMS is useful when data has clear relationships and needs structured queries, constraints and transactions.

## Practical Files

- `relational_database.sql` creates related tables and demonstrates the relationships.
- `crud_operations.sql` demonstrates inserting, reading, updating and deleting records, along with WHERE, IN, BETWEEN and LIKE filters.

## How to Run

1. Open MySQL Workbench or the MySQL command line.
2. Run `relational_database.sql` first.
3. Run `crud_operations.sql`.
4. Check the result grids after each SELECT statement.

## Conclusion

I practised creating related tables, using primary and foreign keys, understanding normalization and performing basic SQL CRUD and filtering operations.
