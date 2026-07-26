package com.cognizant.dn5.employeelinkedlist;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeLinkedListTest {

    private EmployeeLinkedList list;

    @BeforeEach
    public void setUp() {
        list = new EmployeeLinkedList();
    }

    @Test
    public void testAddAndSearch() {
        list.add(new Employee("E001", "Alice", "Manager", 70000));
        list.add(new Employee("E002", "Bob", "Developer", 50000));

        Employee e = list.search("E002");
        assertNotNull(e);
        assertEquals("Bob", e.getName());

        assertNull(list.search("E003"));
    }

    @Test
    public void testDelete() {
        list.add(new Employee("E001", "Alice", "Manager", 70000));
        list.add(new Employee("E002", "Bob", "Developer", 50000));

        assertTrue(list.delete("E001"));
        assertNull(list.search("E001"));
        assertNotNull(list.search("E002"));

        assertFalse(list.delete("E003"));
    }
}
