-- Exercise 3: Stored Procedures with IN/OUT parameters and Exception Handling

SET SERVEROUTPUT ON;

-- ============================================================
-- Table setup (run once)
-- ============================================================
CREATE TABLE bank_accounts (
    account_id   NUMBER PRIMARY KEY,
    owner_name   VARCHAR2(100),
    balance      NUMBER(15,2)
);

INSERT INTO bank_accounts VALUES (1001, 'Alice Johnson', 50000);
INSERT INTO bank_accounts VALUES (1002, 'Bob Smith',     20000);
INSERT INTO bank_accounts VALUES (1003, 'Carol Davis',    5000);
COMMIT;

-- ============================================================
-- Procedure 1: Transfer funds between accounts
-- IN:  p_from_id, p_to_id, p_amount
-- OUT: p_status (SUCCESS / error message)
-- ============================================================
CREATE OR REPLACE PROCEDURE transfer_funds(
    p_from_id IN  bank_accounts.account_id%TYPE,
    p_to_id   IN  bank_accounts.account_id%TYPE,
    p_amount  IN  NUMBER,
    p_status  OUT VARCHAR2
) AS
    v_from_balance bank_accounts.balance%TYPE;
    v_to_exists    NUMBER;

    insufficient_funds EXCEPTION;
    PRAGMA EXCEPTION_INIT(insufficient_funds, -20001);
BEGIN
    -- Validate amount
    IF p_amount <= 0 THEN
        RAISE_APPLICATION_ERROR(-20002, 'Transfer amount must be positive');
    END IF;

    -- Check source balance
    SELECT balance INTO v_from_balance
    FROM bank_accounts
    WHERE account_id = p_from_id
    FOR UPDATE;                           -- lock row

    IF v_from_balance < p_amount THEN
        RAISE_APPLICATION_ERROR(-20001, 'Insufficient funds in account ' || p_from_id);
    END IF;

    -- Check destination exists
    SELECT COUNT(*) INTO v_to_exists
    FROM bank_accounts
    WHERE account_id = p_to_id;

    IF v_to_exists = 0 THEN
        RAISE_APPLICATION_ERROR(-20003, 'Destination account ' || p_to_id || ' not found');
    END IF;

    -- Perform transfer
    UPDATE bank_accounts SET balance = balance - p_amount WHERE account_id = p_from_id;
    UPDATE bank_accounts SET balance = balance + p_amount WHERE account_id = p_to_id;
    COMMIT;

    p_status := 'SUCCESS: Transferred ' || p_amount || ' from ' || p_from_id || ' to ' || p_to_id;

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        ROLLBACK;
        p_status := 'ERROR: Source account ' || p_from_id || ' not found';
    WHEN OTHERS THEN
        ROLLBACK;
        p_status := 'ERROR: ' || SQLERRM;
END transfer_funds;
/

-- ============================================================
-- Procedure 2: Get account summary
-- IN:  p_account_id
-- OUT: p_owner, p_balance, p_status
-- ============================================================
CREATE OR REPLACE PROCEDURE get_account_summary(
    p_account_id IN  bank_accounts.account_id%TYPE,
    p_owner      OUT bank_accounts.owner_name%TYPE,
    p_balance    OUT bank_accounts.balance%TYPE,
    p_status     OUT VARCHAR2
) AS
BEGIN
    SELECT owner_name, balance
    INTO   p_owner, p_balance
    FROM   bank_accounts
    WHERE  account_id = p_account_id;

    p_status := 'SUCCESS';

EXCEPTION
    WHEN NO_DATA_FOUND THEN
        p_owner   := NULL;
        p_balance := NULL;
        p_status  := 'ERROR: Account ' || p_account_id || ' not found';
    WHEN OTHERS THEN
        p_status  := 'ERROR: ' || SQLERRM;
END get_account_summary;
/

-- ============================================================
-- Test the procedures
-- ============================================================
DECLARE
    v_status  VARCHAR2(200);
    v_owner   VARCHAR2(100);
    v_balance NUMBER;
BEGIN
    -- Successful transfer
    transfer_funds(1001, 1002, 5000, v_status);
    DBMS_OUTPUT.PUT_LINE('Transfer result: ' || v_status);

    -- Insufficient funds
    transfer_funds(1003, 1001, 10000, v_status);
    DBMS_OUTPUT.PUT_LINE('Transfer result: ' || v_status);

    -- Account summary
    get_account_summary(1001, v_owner, v_balance, v_status);
    DBMS_OUTPUT.PUT_LINE('Summary: ' || v_owner || ', Balance: ' || v_balance || ', Status: ' || v_status);

    -- Non-existent account
    get_account_summary(9999, v_owner, v_balance, v_status);
    DBMS_OUTPUT.PUT_LINE('Summary status: ' || v_status);
END;
/
