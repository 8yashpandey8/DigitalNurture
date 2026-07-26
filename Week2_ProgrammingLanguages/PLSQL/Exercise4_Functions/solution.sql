-- Exercise 4: Functions
CREATE OR REPLACE FUNCTION calculate_annual_salary (
    p_monthly_salary IN NUMBER
) RETURN NUMBER IS
BEGIN
    RETURN p_monthly_salary * 12;
END calculate_annual_salary;
/
