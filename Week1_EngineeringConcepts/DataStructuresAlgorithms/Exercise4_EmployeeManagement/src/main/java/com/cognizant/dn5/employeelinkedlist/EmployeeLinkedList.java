package com.cognizant.dn5.employeelinkedlist;

public class EmployeeLinkedList {
    private class Node {
        Employee employee;
        Node next;

        Node(Employee employee) {
            this.employee = employee;
            this.next = null;
        }
    }

    private Node head;

    public void add(Employee employee) {
        Node newNode = new Node(employee);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public Employee search(String employeeId) {
        Node current = head;
        while (current != null) {
            if (current.employee.getEmployeeId().equals(employeeId)) {
                return current.employee;
            }
            current = current.next;
        }
        return null;
    }

    public boolean delete(String employeeId) {
        if (head == null) return false;

        if (head.employee.getEmployeeId().equals(employeeId)) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null && !current.next.employee.getEmployeeId().equals(employeeId)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
            return true;
        }

        return false;
    }

    public void traverse() {
        Node current = head;
        while (current != null) {
            System.out.println(current.employee);
            current = current.next;
        }
    }
}
