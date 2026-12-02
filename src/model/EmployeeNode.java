
package model;

public class EmployeeNode {

    // Employee information stored in this node
    private Employee employee;

    // References to the two possible child nodes
    private EmployeeNode left;
    private EmployeeNode right;

    // Constructor
    public EmployeeNode(Employee employee) {
        this.employee = employee;
        this.left = null;
        this.right = null;
    }

    // Getters
    public Employee getEmployee() {
        return employee;
    }

    public EmployeeNode getLeft() {
        return left;
    }

    public EmployeeNode getRight() {
        return right;
    }

    // Setters
    public void setLeft(EmployeeNode left) {
        this.left = left;
    }

    public void setRight(EmployeeNode right) {
        this.right = right;
    }
}

