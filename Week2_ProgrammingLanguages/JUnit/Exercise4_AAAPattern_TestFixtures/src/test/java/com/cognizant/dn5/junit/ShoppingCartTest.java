package com.cognizant.dn5.junit;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ShoppingCart – AAA Pattern & Test Fixtures")
class ShoppingCartTest {

    private ShoppingCart cart;

    @BeforeAll
    static void initSuite() {
        System.out.println(">>> ShoppingCartTest suite starting");
    }

    @AfterAll
    static void tearDownSuite() {
        System.out.println(">>> ShoppingCartTest suite complete");
    }

    @BeforeEach
    void setUp() {
        // ARRANGE (shared setup)
        cart = new ShoppingCart();
        cart.addItem("Apple", 1.50);
        cart.addItem("Bread", 2.25);
        System.out.println("Cart initialized with 2 items");
    }

    @AfterEach
    void tearDown() {
        cart.clear();
        System.out.println("Cart cleared after test");
    }

    @Test
    @DisplayName("Adding item increases count")
    void addItem_increasesItemCount() {
        // ARRANGE
        int initialCount = cart.getItemCount();

        // ACT
        cart.addItem("Milk", 1.20);

        // ASSERT
        assertEquals(initialCount + 1, cart.getItemCount());
    }

    @Test
    @DisplayName("Total is sum of all item prices")
    void getTotal_returnsCorrectSum() {
        // ARRANGE – cart pre-loaded by @BeforeEach with Apple(1.50) + Bread(2.25)

        // ACT
        double total = cart.getTotal();

        // ASSERT
        assertEquals(3.75, total, 0.001);
    }

    @Test
    @DisplayName("Removing item decreases count and adjusts total")
    void removeItem_adjustsCartCorrectly() {
        // ARRANGE - already has Apple and Bread

        // ACT
        cart.removeItem("Apple");

        // ASSERT
        assertEquals(1, cart.getItemCount());
        assertEquals(2.25, cart.getTotal(), 0.001);
    }

    @Test
    @DisplayName("Negative price throws exception")
    void addItem_negativePrice_throwsException() {
        // ARRANGE
        String itemName = "InvalidItem";

        // ACT + ASSERT
        assertThrows(IllegalArgumentException.class,
            () -> cart.addItem(itemName, -5.0));
    }
}
