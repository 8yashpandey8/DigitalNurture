package com.cognizant.dn5.sorting;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class OrderSorterTest {

    private Order[] orders;

    @BeforeEach
    public void setUp() {
        orders = new Order[]{
                new Order("1", "Alice", 250.0),
                new Order("2", "Bob", 150.0),
                new Order("3", "Charlie", 350.0),
                new Order("4", "David", 100.0)
        };
    }

    @Test
    public void testBubbleSort() {
        OrderSorter.bubbleSort(orders);
        assertEquals(350.0, orders[0].getTotalPrice());
        assertEquals(250.0, orders[1].getTotalPrice());
        assertEquals(150.0, orders[2].getTotalPrice());
        assertEquals(100.0, orders[3].getTotalPrice());
    }

    @Test
    public void testQuickSort() {
        OrderSorter.quickSort(orders, 0, orders.length - 1);
        assertEquals(350.0, orders[0].getTotalPrice());
        assertEquals(250.0, orders[1].getTotalPrice());
        assertEquals(150.0, orders[2].getTotalPrice());
        assertEquals(100.0, orders[3].getTotalPrice());
    }
}
