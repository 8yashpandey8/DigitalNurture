-- Exercise 5: Triggers
CREATE OR REPLACE TRIGGER before_employee_update
BEFORE UPDATE OF salary ON employees
FOR EACH ROW
BEGIN
    IF :NEW.salary < 0 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Salary cannot be negative.');
    END IF;
END before_employee_update;
/
