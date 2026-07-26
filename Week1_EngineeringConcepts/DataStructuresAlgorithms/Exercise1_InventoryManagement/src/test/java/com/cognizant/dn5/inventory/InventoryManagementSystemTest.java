package com.cognizant.dn5.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryManagementSystemTest {
    private InventoryManagementSystem inventorySystem;

    @BeforeEach
    public void setUp() {
        inventorySystem = new InventoryManagementSystem();
    }

    @Test
    public void testAddAndGetProduct() {
        Product p1 = new Product("P001", "Laptop", 10, 1500.00);
        inventorySystem.addProduct(p1);

        Product retrieved = inventorySystem.getProduct("P001");
        assertNotNull(retrieved);
        assertEquals("Laptop", retrieved.getProductName());
        assertEquals(10, retrieved.getQuantity());
    }

    @Test
    public void testUpdateProduct() {
        Product p1 = new Product("P001", "Laptop", 10, 1500.00);
        inventorySystem.addProduct(p1);

        Product updatedP1 = new Product("P001", "Gaming Laptop", 15, 2000.00);
        inventorySystem.updateProduct("P001", updatedP1);

        Product retrieved = inventorySystem.getProduct("P001");
        assertEquals("Gaming Laptop", retrieved.getProductName());
        assertEquals(15, retrieved.getQuantity());
        assertEquals(2000.00, retrieved.getPrice());
    }

    @Test
    public void testDeleteProduct() {
        Product p1 = new Product("P001", "Laptop", 10, 1500.00);
        inventorySystem.addProduct(p1);

        assertNotNull(inventorySystem.getProduct("P001"));
        inventorySystem.deleteProduct("P001");
        assertNull(inventorySystem.getProduct("P001"));
    }
}
