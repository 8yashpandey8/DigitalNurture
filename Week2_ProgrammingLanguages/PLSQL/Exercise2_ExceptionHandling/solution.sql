-- Exercise 2: Exception Handling
DECLARE
    v_name VARCHAR2(100);
BEGIN
    SELECT first_name INTO v_name FROM employees WHERE employee_id = 99999;
    DBMS_OUTPUT.PUT_LINE('Name: ' || v_name);
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        DBMS_OUTPUT.PUT_LINE('Error: No employee found with the given ID.');
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('An unexpected error occurred: ' || SQLERRM);
END;
/
