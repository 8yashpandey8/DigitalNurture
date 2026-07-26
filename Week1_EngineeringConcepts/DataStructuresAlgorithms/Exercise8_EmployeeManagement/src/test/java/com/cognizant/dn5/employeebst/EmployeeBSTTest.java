package com.cognizant.dn5.employeebst;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeBSTTest {

    private EmployeeBST bst;

    @BeforeEach
    public void setUp() {
        bst = new EmployeeBST();
    }

    @Test
    public void testInsertAndSearch() {
        bst.insert(new Employee(102, "Bob", "Developer", 50000));
        bst.insert(new Employee(101, "Alice", "Manager", 70000));
        bst.insert(new Employee(103, "Charlie", "QA", 40000));

        Employee e = bst.search(101);
        assertNotNull(e);
        assertEquals("Alice", e.getName());

        assertNull(bst.search(104));
    }

    @Test
    public void testDelete() {
        bst.insert(new Employee(102, "Bob", "Developer", 50000));
        bst.insert(new Employee(101, "Alice", "Manager", 70000));
        bst.insert(new Employee(103, "Charlie", "QA", 40000));

        assertNotNull(bst.search(101));
        bst.delete(101);
        assertNull(bst.search(101));

        assertNotNull(bst.search(103)); // Should still exist
    }
}
