
package model;

//represents one individual node in the employee binary tree
public class EmployeeNode {

    //stores the employee object and all its info
    private Employee employee;

    //It reference to the two possible child nodes(left and right)
    private EmployeeNode left;
    private EmployeeNode right;

    // Constructor
    public EmployeeNode(Employee employee) {
        this.employee = employee;
        this.left = null; // New nodes start without any child nodes
        this.right = null; 
    }

    // Getters:allow other classes to access the node info
    public Employee getEmployee() {
        return employee;
    }

    public EmployeeNode getLeft() {
        return left;
    }

    public EmployeeNode getRight() {
        return right;
    }

    // Setters: allow the tree to connect child nodes
    public void setLeft(EmployeeNode left) {
        this.left = left;
    }

    public void setRight(EmployeeNode right) {
        this.right = right;
    }
}

