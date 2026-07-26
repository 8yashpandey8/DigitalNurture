-- Exercise 6: Packages
-- Package Specification
CREATE OR REPLACE PACKAGE employee_pkg IS
    FUNCTION get_annual_salary(p_emp_id NUMBER) RETURN NUMBER;
    PROCEDURE update_salary(p_emp_id NUMBER, p_new_salary NUMBER);
END employee_pkg;
/

-- Package Body
CREATE OR REPLACE PACKAGE BODY employee_pkg IS
    FUNCTION get_annual_salary(p_emp_id NUMBER) RETURN NUMBER IS
        v_salary NUMBER;
    BEGIN
        SELECT salary INTO v_salary FROM employees WHERE employee_id = p_emp_id;
        RETURN v_salary * 12;
    END get_annual_salary;

    PROCEDURE update_salary(p_emp_id NUMBER, p_new_salary NUMBER) IS
    BEGIN
        UPDATE employees SET salary = p_new_salary WHERE employee_id = p_emp_id;
    END update_salary;
END employee_pkg;
/
