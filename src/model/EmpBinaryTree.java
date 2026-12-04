package model;

import java.util.LinkedList;
import java.util.Queue;

//binary tree of employees
public class EmpBinaryTree {

    // The first node of the tree
    private EmployeeNode root;

    // Constructor: starts with an empty tree
    public EmpBinaryTree() {
        root = null;
    }

    //adds a new employee to the tree using level-order insertion
    public void insert(Employee employee) {

        // a new node to store the employee
        EmployeeNode newNode = new EmployeeNode(employee);

        //If the tree is empty, the new employee becomes the root
        if (root == null) {
            root = newNode;
            return;
        }

        //A queue.
        //used to visit existing nodes from left to right
        Queue<EmployeeNode> queue = new LinkedList<>();
        queue.add(root);

        //continue checking nodes until an empty position is found
        while (!queue.isEmpty()) {

            //remove the next node from the front of the queue
            EmployeeNode current = queue.remove();

            // Check if the current node has an empty left child
            if (current.getLeft() == null) {
                current.setLeft(newNode);
                return;
            } else {
                //if the left child exists, add it to the queue to check later
                queue.add(current.getLeft());
            }

            // Check the right child after checking the left child
            if (current.getRight() == null) {
                current.setRight(newNode);
                return;
            } else {
                // If the right child exists, add it to the queue
                queue.add(current.getRight());
            }
        }
    }

    // Displays all employees using level-order traversal
    public void displayLevelOrder() {

        // Check if there are any nodes in the tree
        if (root == null) {
            System.out.println("The tree is empty.");
            return;
        }

        // Use a queue to visit the nodes level by level
        Queue<EmployeeNode> queue = new LinkedList<>();
        queue.add(root);

        System.out.println("\nEmployee Hierarchy:");

        //Continuation until every node has been visited
        while (!queue.isEmpty()) {

            // Get the next node from the queue
            EmployeeNode current = queue.remove();

            // Display the employee stored in the current node
            System.out.println(current.getEmployee());

            // Add the left child to the queue if it exists
            if (current.getLeft() != null) {
                queue.add(current.getLeft());
            }

            // Add the right child to the queue if it exists
            if (current.getRight() != null) {
                queue.add(current.getRight());
            }
        }
    }

    // Returns the total number of nodes in the tree
    public int countNodes() {
        return countNodes(root);
    }

    // counts the nodes in the left and right branches
    private int countNodes(EmployeeNode node) {

        // An empty position contains no nodes
        if (node == null) {
            return 0;
        }

        // Count the current node plus all nodes in both branches
        return 1 + countNodes(node.getLeft())
                 + countNodes(node.getRight());
    }

    // Returns the height of the tree
    public int getHeight() {
        return getHeight(root);
    }

    //calculates the height of each branch
    private int getHeight(EmployeeNode node) {

        // An empty tree or branch has height zero
        if (node == null) {
            return 0;
        }

        // It calculate the height of the left and right branches
        int leftHeight = getHeight(node.getLeft());
        int rightHeight = getHeight(node.getRight());

        // Add the current node to the longest branch
        return 1 + Math.max(leftHeight, rightHeight);
    }
}