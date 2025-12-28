# Mobile Apps Development – Coding Assignment #1 Explanation

## Overview

This project implements a simple banking system in Java as specified in the assignment. It consists of three account types—**Standard**, **Basic** and **Premium**—that all conform to a common interface `IAccount`. A separate `Bank` class manages a collection of accounts and provides basic operations for opening, closing, and querying accounts.

### Account Interface (`IAccount`)

Each account class implements the following methods:

- **`void Deposit(double amount)`** – Adds a positive amount to the account balance. Non‑positive amounts are ignored.
- **`double Withdraw(double amount)`** – Removes money from the account according to account rules and returns the actual withdrawn amount. Non‑positive requests result in no withdrawal.
- **`double GetCurrentBalance()`** – Returns the current balance of the account.
- **`int GetAccountNumber()`** – Returns the unique account number.

### Standard Account

A standard account allows overdraft up to a negative credit limit. The constructor takes an account number and a credit limit. If a positive limit is provided, it is treated as zero to comply with the assignment. When withdrawing, the maximum amount available is the current balance minus the credit limit. Any request greater than this available amount is capped, and the balance is reduced accordingly.

### Basic Account

Basic accounts do not permit overdrafts and have a per‑transaction withdrawal limit. The constructor accepts an account number and a positive withdrawal limit. Withdrawals are capped at the smaller of the requested amount, the withdrawal limit, and the current balance. The balance never drops below zero.

### Premium Account

Premium accounts behave like standard accounts without any credit limit. They take only an account number on construction and allow unlimited overdraft. Withdrawals reduce the balance by the requested amount regardless of the current balance.

### Bank Class

The bank class implements the `IBank` interface and maintains an internal list of accounts. It provides methods to:

- **Open an account** (`OpenAccount`) – Adds a new account if it does not already exist in the bank.
- **Close an account** (`CloseAccount`) – Removes an account if its balance is non‑negative; otherwise prints a message indicating that the account cannot be closed due to debt.
- **List all accounts** (`GetAllAccounts`) – Returns all accounts managed by the bank.
- **List accounts in debt** (`GetAllAccountsInDebt`) – Returns accounts with negative balances.
- **List accounts by balance** (`GetAllAccountsWithBalance`) – Returns accounts with balances above a specified threshold.

## Compilation & Execution

To compile this project, ensure you have Java Development Kit (JDK) 17 or later installed. Navigate into the `MarcelBank` directory and run:

```sh
javac *.java
```

You can then write a simple `main` class or test harness to create accounts, perform transactions, and query the bank as needed.

## Conclusion

The implementation closely follows the requirements outlined in the assignment PDF. Each class uses the exact names and method signatures specified, ensuring compatibility with automatic tests. The project structure is kept simple, with all classes in the default package for ease of compilation and grading."# marcelbankhw" 
