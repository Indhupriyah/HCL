# Day 21 - SQL Transactions and ACID Properties

## Topics Covered

- COMMIT
- ROLLBACK
- ACID properties
- Transaction isolation levels

## What I Learned

A transaction is a group of SQL statements treated as one unit of work.

### COMMIT and ROLLBACK

- **COMMIT:** Permanently saves the changes made in the current transaction.
- **ROLLBACK:** Cancels the uncommitted changes made in the current transaction.

### ACID Properties

- **Atomicity:** Either all operations in a transaction happen or none of them happen.
- **Consistency:** A transaction keeps the database rules and constraints valid.
- **Isolation:** Concurrent transactions should not interfere with each other in an unsafe way.
- **Durability:** Once committed, the changes remain saved even after a system failure.

### Isolation Levels

MySQL supports these isolation levels:

- READ UNCOMMITTED
- READ COMMITTED
- REPEATABLE READ
- SERIALIZABLE

Higher isolation can reduce concurrency problems, but may also increase waiting or locking. The correct level depends on the application.

## Practical File

- `transactions.sql` creates a sample bank account table and demonstrates ROLLBACK and COMMIT.
- It also displays the current transaction isolation level and shows how to set a session isolation level.

## How to Run

1. Open MySQL Workbench or the MySQL command line.
2. Run `transactions.sql`.
3. Check the SELECT results after ROLLBACK and COMMIT.
4. Run the script in a practice database, not on real financial data.

## Conclusion

I practised using transactions to control database changes and learned why ACID properties and isolation levels are important for reliable database operations.
