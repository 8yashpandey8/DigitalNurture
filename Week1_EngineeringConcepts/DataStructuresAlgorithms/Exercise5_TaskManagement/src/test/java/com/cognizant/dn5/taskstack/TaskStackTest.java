package com.cognizant.dn5.taskstack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaskStackTest {

    private TaskStack stack;

    @BeforeEach
    public void setUp() {
        stack = new TaskStack();
    }

    @Test
    public void testPushAndPeek() {
        assertTrue(stack.isEmpty());
        stack.push(new Task("T001", "Design DB", "In Progress"));
        assertFalse(stack.isEmpty());

        Task top = stack.peek();
        assertNotNull(top);
        assertEquals("T001", top.getTaskId());
    }

    @Test
    public void testPop() {
        stack.push(new Task("T001", "Design DB", "In Progress"));
        stack.push(new Task("T002", "Implement API", "Not Started"));

        Task top = stack.pop();
        assertNotNull(top);
        assertEquals("T002", top.getTaskId());

        assertEquals("T001", stack.peek().getTaskId());
    }

    @Test
    public void testEmptyStack() {
        assertNull(stack.pop());
        assertNull(stack.peek());
    }
}
