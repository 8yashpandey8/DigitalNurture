-- Exercise 7: Cursors
DECLARE
    CURSOR emp_cursor IS
        SELECT first_name, salary FROM employees WHERE department_id = 10;
    v_first_name employees.first_name%TYPE;
    v_salary employees.salary%TYPE;
BEGIN
    OPEN emp_cursor;
    LOOP
        FETCH emp_cursor INTO v_first_name, v_salary;
        EXIT WHEN emp_cursor%NOTFOUND;
        DBMS_OUTPUT.PUT_LINE('Employee: ' || v_first_name || ' - Salary: ' || v_salary);
    END LOOP;
    CLOSE emp_cursor;
END;
/
