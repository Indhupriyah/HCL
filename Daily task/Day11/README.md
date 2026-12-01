# Day 11 - JDBC Basics in Java

## 1. Introduction

JDBC stands for Java Database Connectivity.

It is an API that allows Java applications to connect with databases like MySQL, execute SQL queries and retrieve data.

For example, a Java application can use JDBC to save student details or product information in a MySQL database.

## 2. Why JDBC?

JDBC is used to:

- Connect Java applications to databases.
- Insert new records.
- Retrieve stored data.
- Update existing records.
- Delete records.

## 3. Important JDBC Components

| Component | Purpose |
|---|---|
| DriverManager | Establishes a database connection |
| Connection | Represents the connection to the database |
| Statement | Executes SQL queries |
| PreparedStatement | Executes parameterized SQL queries |
| ResultSet | Stores the results returned by a SELECT query |

## 4. Steps to Connect Java with MySQL

1. Add the MySQL JDBC driver to the project.
2. Import the required JDBC package.
3. Establish a database connection.
4. Create a Statement or PreparedStatement.
5. Execute the SQL query.
6. Process the result.
7. Close the connection and other resources.

## 5. Types of JDBC Statements

- **Statement:** Used to execute simple SQL queries.
- **PreparedStatement:** Used for parameterized queries. It helps prevent SQL injection when values are supplied as parameters.
- **CallableStatement:** Used to call stored procedures.

## 6. CRUD Operations Using JDBC

CRUD represents the four basic database operations:

| Operation | SQL Command | Purpose |
|---|---|---|
| Create | INSERT | Add new records |
| Read | SELECT | Retrieve records |
| Update | UPDATE | Modify records |
| Delete | DELETE | Remove records |

## 7. JDBC in Student Second-Hand Marketplace

JDBC can connect the Java application to MySQL to:

- Store student account details.
- Add product listings.
- Search available products.
- Update product prices.
- Delete product listings.

## 8. What I Learned

- JDBC connects Java applications with databases.
- DriverManager helps establish connections.
- PreparedStatement executes parameterized queries.
- ResultSet holds retrieved records.
- JDBC supports CRUD operations.
- Java and MySQL can work together using JDBC.