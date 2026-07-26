package com.cognizant.dn5.taskstack;

public class TaskStack {
    private class Node {
        Task task;
        Node next;

        Node(Task task) {
            this.task = task;
            this.next = null;
        }
    }

    private Node top;

    public TaskStack() {
        this.top = null;
    }

    public void push(Task task) {
        Node newNode = new Node(task);
        newNode.next = top;
        top = newNode;
    }

    public Task pop() {
        if (isEmpty()) {
            return null;
        }
        Task task = top.task;
        top = top.next;
        return task;
    }

    public Task peek() {
        if (isEmpty()) {
            return null;
        }
        return top.task;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
