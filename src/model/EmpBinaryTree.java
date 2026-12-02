
package model;

import java.util.LinkedList;
import java.util.Queue;

public class EmpBinaryTree {

    private EmployeeNode root;

    // Constructor
    public EmpBinaryTree() {
        root = null;
    }

    // Insert an employee using level-order insertion
    public void insert(Employee employee) {

        EmployeeNode newNode = new EmployeeNode(employee);

        // If the tree is empty, the employee becomes the root
        if (root == null) {
            root = newNode;
            return;
        }

        // Queue helps us visit nodes level by level
        Queue<EmployeeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {

            EmployeeNode current = queue.remove();

            // Fill the left child first
            if (current.getLeft() == null) {
                current.setLeft(newNode);
                return;
            } else {
                queue.add(current.getLeft());
            }

            // Then fill the right child
            if (current.getRight() == null) {
                current.setRight(newNode);
                return;
            } else {
                queue.add(current.getRight());
            }
        }
    }

    // Display employees using level-order traversal
    public void displayLevelOrder() {

        if (root == null) {
            System.out.println("The tree is empty.");
            return;
        }

        Queue<EmployeeNode> queue = new LinkedList<>();
        queue.add(root);

        System.out.println("\nEmployee Hierarchy:");

        while (!queue.isEmpty()) {

            EmployeeNode current = queue.remove();

            System.out.println(current.getEmployee());

            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }
    }

    // Count the total number of nodes
    public int countNodes() {
        return countNodes(root);
    }

    private int countNodes(EmployeeNode node) {

        if (node == null) {
            return 0;
        }

        return 1 + countNodes(node.getLeft())
                 + countNodes(node.getRight());
    }

    // Calculate the height of the tree
    public int getHeight() {
        return getHeight(root);
    }

    private int getHeight(EmployeeNode node) {

        if (node == null) {
            return 0;
        }

        int leftHeight = getHeight(node.getLeft());
        int rightHeight = getHeight(node.getRight());

        return 1 + Math.max(leftHeight, rightHeight);
    }
}

