package com.dn.junit;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeAll
    static void setUpAll() { System.out.println("BeforeAll: Runs once before all tests"); }

    @BeforeEach
    void setUp() {
        System.out.println("BeforeEach: Runs before each test");
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        System.out.println("Test: testAdd");
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void testSubtract() {
        System.out.println("Test: testSubtract");
        assertEquals(1, calculator.subtract(4, 3));
    }

    @AfterEach
    void tearDown() { System.out.println("AfterEach: Runs after each test"); }

    @AfterAll
    static void tearDownAll() { System.out.println("AfterAll: Runs once after all tests"); }
}
