-- Day 21: Transactions, COMMIT, ROLLBACK and Isolation Levels

CREATE DATABASE IF NOT EXISTS day21_transactions;
USE day21_transactions;

DROP TABLE IF EXISTS bank_accounts;

CREATE TABLE bank_accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50) NOT NULL,
    balance DECIMAL(10,2) NOT NULL CHECK (balance >= 0)
);

INSERT INTO bank_accounts (account_id, account_holder, balance) VALUES
(1, 'Arun', 5000.00),
(2, 'Bala', 3000.00);

-- Check the initial balances.
SELECT * FROM bank_accounts ORDER BY account_id;

-- ROLLBACK: transfer is cancelled, so balances return to their
-- original values.
START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 1000.00
WHERE account_id = 1;

UPDATE bank_accounts
SET balance = balance + 1000.00
WHERE account_id = 2;

ROLLBACK;

-- Verify that the transfer was not saved.
SELECT * FROM bank_accounts ORDER BY account_id;

-- COMMIT: this transfer is saved permanently.
START TRANSACTION;

UPDATE bank_accounts
SET balance = balance - 500.00
WHERE account_id = 1;

UPDATE bank_accounts
SET balance = balance + 500.00
WHERE account_id = 2;

COMMIT;

-- Verify the committed balances.
SELECT * FROM bank_accounts ORDER BY account_id;

-- Check the current session isolation level.
SELECT @@transaction_isolation;

-- Change the session isolation level for this connection.
SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;

SELECT @@transaction_isolation;
