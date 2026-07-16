-- Exercise 1: PL/SQL Control Structures
-- Demonstrates IF-THEN-ELSE, CASE, and LOOP constructs

SET SERVEROUTPUT ON;

-- ============================================================
-- 1. IF-THEN-ELSE: Categorize a bank account balance
-- ============================================================
DECLARE
    v_balance    NUMBER := 15000;
    v_category   VARCHAR2(20);
BEGIN
    IF v_balance >= 50000 THEN
        v_category := 'PREMIUM';
    ELSIF v_balance >= 10000 THEN
        v_category := 'STANDARD';
    ELSE
        v_category := 'BASIC';
    END IF;

    DBMS_OUTPUT.PUT_LINE('Balance: ' || v_balance || ' => Category: ' || v_category);
END;
/

-- ============================================================
-- 2. CASE Statement: Determine interest rate by account type
-- ============================================================
DECLARE
    v_account_type  VARCHAR2(10) := 'SAVINGS';
    v_interest_rate NUMBER;
BEGIN
    v_interest_rate := CASE v_account_type
        WHEN 'SAVINGS'  THEN 3.5
        WHEN 'CURRENT'  THEN 1.0
        WHEN 'FD'       THEN 7.0
        WHEN 'RD'       THEN 6.5
        ELSE 0.0
    END;

    DBMS_OUTPUT.PUT_LINE('Account Type: ' || v_account_type ||
                         ' => Interest Rate: ' || v_interest_rate || '%');
END;
/

-- ============================================================
-- 3. LOOP variants: Print multiplication table of 5
-- ============================================================
DECLARE
    v_i NUMBER := 1;
BEGIN
    DBMS_OUTPUT.PUT_LINE('--- Basic LOOP ---');
    LOOP
        DBMS_OUTPUT.PUT_LINE('5 x ' || v_i || ' = ' || (5 * v_i));
        v_i := v_i + 1;
        EXIT WHEN v_i > 10;
    END LOOP;

    DBMS_OUTPUT.PUT_LINE('--- WHILE LOOP ---');
    v_i := 1;
    WHILE v_i <= 10 LOOP
        DBMS_OUTPUT.PUT_LINE('5 x ' || v_i || ' = ' || (5 * v_i));
        v_i := v_i + 1;
    END LOOP;

    DBMS_OUTPUT.PUT_LINE('--- FOR LOOP ---');
    FOR i IN 1..10 LOOP
        DBMS_OUTPUT.PUT_LINE('5 x ' || i || ' = ' || (5 * i));
    END LOOP;
END;
/

-- ============================================================
-- 4. Cursor FOR loop: Process all employees in a department
-- (Uses Oracle HR schema tables as example)
-- ============================================================
DECLARE
    CURSOR c_emp IS
        SELECT employee_id, first_name, salary
        FROM employees
        WHERE department_id = 60;
BEGIN
    FOR r_emp IN c_emp LOOP
        IF r_emp.salary < 5000 THEN
            DBMS_OUTPUT.PUT_LINE(r_emp.first_name || ' qualifies for raise');
        ELSE
            DBMS_OUTPUT.PUT_LINE(r_emp.first_name || ' salary OK: ' || r_emp.salary);
        END IF;
    END LOOP;
END;
/
