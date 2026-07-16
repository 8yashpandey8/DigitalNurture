package com.cognizant.dn5.junit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator – JUnit 5 Setup Verification")
class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("Should add two positive numbers")
    void add_twoPositiveNumbers_returnsSum() {
        assertEquals(5, calc.add(2, 3), "2 + 3 should equal 5");
    }

    @Test
    @DisplayName("Should subtract correctly")
    void subtract_returnsCorrectResult() {
        assertEquals(1, calc.subtract(4, 3));
    }

    @Test
    @DisplayName("JUnit 5 is set up and running")
    void junit5_isSetupCorrectly() {
        assertTrue(true, "JUnit 5 is properly configured");
    }
}
