# Exercise 3 – Stored Procedures

## Problem Statement
Create PL/SQL stored procedures with IN/OUT parameters and robust exception handling for a banking scenario.

## Procedures

### `transfer_funds(p_from_id, p_to_id, p_amount, p_status OUT)`
- Validates amount > 0
- Checks source account balance (locks row with `FOR UPDATE`)
- Raises custom exceptions for insufficient funds / missing accounts
- Commits on success, rolls back on any error

### `get_account_summary(p_account_id, p_owner OUT, p_balance OUT, p_status OUT)`
- Retrieves owner name and balance by account ID
- Returns descriptive status in OUT parameter

## Exception Handling Strategy

| Exception | Code | Handling |
|---|---|---|
| `NO_DATA_FOUND` | Built-in | Rollback + status message |
| `insufficient_funds` | -20001 | Rollback + status |
| Invalid amount | -20002 | Raised before any DML |
| Missing destination | -20003 | Rollback + status |
| `OTHERS` | Any | Rollback + `SQLERRM` in status |

## How to Run
```sql
-- In SQL*Plus or SQL Developer:
@solution.sql
```
