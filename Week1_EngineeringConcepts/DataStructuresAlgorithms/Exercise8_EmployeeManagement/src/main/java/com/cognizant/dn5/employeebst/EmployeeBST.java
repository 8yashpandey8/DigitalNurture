package com.cognizant.dn5.employeebst;

public class EmployeeBST {
    private class Node {
        Employee employee;
        Node left, right;

        Node(Employee employee) {
            this.employee = employee;
            this.left = this.right = null;
        }
    }

    private Node root;

    public EmployeeBST() {
        this.root = null;
    }

    public void insert(Employee employee) {
        root = insertRec(root, employee);
    }

    private Node insertRec(Node root, Employee employee) {
        if (root == null) {
            root = new Node(employee);
            return root;
        }
        if (employee.getEmployeeId() < root.employee.getEmployeeId()) {
            root.left = insertRec(root.left, employee);
        } else if (employee.getEmployeeId() > root.employee.getEmployeeId()) {
            root.right = insertRec(root.right, employee);
        }
        return root;
    }

    public Employee search(int employeeId) {
        Node result = searchRec(root, employeeId);
        return result == null ? null : result.employee;
    }

    private Node searchRec(Node root, int employeeId) {
        if (root == null || root.employee.getEmployeeId() == employeeId) {
            return root;
        }
        if (root.employee.getEmployeeId() > employeeId) {
            return searchRec(root.left, employeeId);
        }
        return searchRec(root.right, employeeId);
    }

    public void delete(int employeeId) {
        root = deleteRec(root, employeeId);
    }

    private Node deleteRec(Node root, int employeeId) {
        if (root == null) return root;

        if (employeeId < root.employee.getEmployeeId()) {
            root.left = deleteRec(root.left, employeeId);
        } else if (employeeId > root.employee.getEmployeeId()) {
            root.right = deleteRec(root.right, employeeId);
        } else {
            // Node with only one child or no child
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;

            // Node with two children: Get the inorder successor
            root.employee = minValue(root.right);
            // Delete the inorder successor
            root.right = deleteRec(root.right, root.employee.getEmployeeId());
        }
        return root;
    }

    private Employee minValue(Node root) {
        Employee minv = root.employee;
        while (root.left != null) {
            minv = root.left.employee;
            root = root.left;
        }
        return minv;
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.employee);
            inorderRec(root.right);
        }
    }
}
