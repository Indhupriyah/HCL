# Day 22 - AI Integration for SQL Query Generation

## Topics Covered

- Generating SQL queries with GitHub Copilot or another AI coding assistant
- Asking AI to create JOIN queries
- Asking AI to create GROUP BY and aggregate queries
- Validating AI-generated SQL before using it

## What I Learned

AI tools can help write SQL queries from a plain-language requirement. But an AI-generated query should not be trusted without checking it.

### Example Prompt

"Write a MySQL 8.0 query to display each department name, the number of students in that department, and the average marks of enrolled students. Use INNER JOIN, GROUP BY and AVG. Explain the query."

### Validating the Generated Query

Before using an AI-generated query, I should check:

1. Are the correct tables and columns used?
2. Are the JOIN conditions based on the correct primary and foreign keys?
3. Can the JOIN create duplicate rows and affect the COUNT or AVG?
4. Is every selected non-aggregated column included in GROUP BY?
5. Are NULL values handled correctly?
6. Does the result match a manually checked query or a small sample dataset?

## Practical File

- `ai_sql_validation.sql` creates sample department, student and enrollment tables.
- It demonstrates an INNER JOIN with COUNT and AVG.
- It includes validation queries to check student counts and find enrollment records without a matching student.

## How to Run

1. Open MySQL Workbench or the MySQL command line.
2. Run `ai_sql_validation.sql`.
3. Review the result grids.
4. Try the example prompt in GitHub Copilot or another AI assistant.
5. Compare the generated query with the practical SQL file and verify the JOIN and aggregation logic.

Note: The SQL file contains a manually prepared example for practising validation. It does not represent a query generated or executed by Copilot.

## Conclusion

I learned how AI tools can assist with SQL query writing and why the generated joins and aggregate results must be checked before using them.
