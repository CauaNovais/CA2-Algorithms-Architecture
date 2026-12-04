package controller;

import java.util.List;

import model.Employee;
import model.EmployeeManager;
import model.ManagerType;
import model.QuickSort;
import model.BinarySearch;
import model.EmpBinaryTree;
import view.EmpView;

public class EmpController {

    //The controller uses the manager to work with employee records
    private EmployeeManager manager;

    // The view is used to display menus and receive user input
    private EmpView view;

    //constructor: receives the employee list and prepares the Model and View
    public EmpController(List<Employee> employees) {
        manager = new EmployeeManager(employees);
        view = new EmpView();
    }

    // Starts the application and keeps showing the menu until the user exits
    public void start() {

        boolean running = true;

        //keeps the menu running while running is true
        while (running) {

            // Display the menu and get the user's choice
            view.displayMenu();

            int choice = view.getMenuChoice();

            // Convert the number entered by the user into a MenuOption enum
            MenuOption option = MenuOption.fromNumber(choice);

            // If the number does not match an option, show an error and repeat
            if (option == null) {
                view.displayMessage("Invalid menu option. Try again.");
                continue;
            }

            // Run the method that matches the selected menu option
            switch (option) {

                case SORT:
                    sortEmployees();
                    break;

                case SEARCH:
                    searchEmployee();
                    break;

                case ADD_RECORDS:
                    addEmployee();
                    break;

                case CREATE_BINARY_TREE:
                    createBinaryTree();
                    break;

                case EXIT:
                    view.displayMessage("Bye!");
                    running = false;
                    break;
            }
        }
    }

    // Sort employees alphabetically using the Quick Sort algorithm
    private void sortEmployees() {

        QuickSort.sort(manager.getEmployees());

        view.displayMessage("\nEmployees sorted alphabetically:");

        List<Employee> employees = manager.getEmployees();

        // Display up to the first 20 employees, or fewer if the list is smaller
        int limit = Math.min(20, employees.size()); //used math method to get the smaller of 20 or the size of the employee list

        for (int i = 0; i < limit; i++) {
            view.displayEmployee(employees.get(i));
        }

        view.displayMessage("Displayed first " + limit + " employees.");
    }

    // Search for an employee by their full name using Binary Search
    private void searchEmployee() {

        // Binary Search only works correctly when the list is sorted
        QuickSort.sort(manager.getEmployees());

        // Ask the user for the employee's full name
        String name = view.getTextInput(
                "Enter the employee's full name: ");

        // Search the sorted employee list for the entered name
        Employee result = BinarySearch.search(
                manager.getEmployees(), name);

        // Display the employee if found, otherwise show an error message
        if (result != null) {
            view.displayMessage("\nEmployee found:");
            view.displayEmployee(result);
        } else {
            view.displayMessage("Employee not found.");
        }
    }

    // Add a new employee using information entered by the user
    private void addEmployee() {

        // Ask for the employee's full name
        String fullName = view.getTextInput(
                "Enter employee's full name: ");

        // Split the full name into first name and last name
        String[] nameParts = fullName.trim().split("\\s+", 2);

        // Make sure the user entered at least a first name and last name
        if (nameParts.length < 2) {
            view.displayMessage("Please enter first and last name.");
            return;
        }

        // Display the available Manager Type options
        view.displayMessage("\nChoose Manager Type:");
        view.displayMessage("1. Senior Manager");
        view.displayMessage("2. Team Lead");
        view.displayMessage("3. Employee");

        int managerChoice = view.getIntegerInput(
                "Enter Manager Type: ");

        // Start with null until a valid Manager Type is selected
        ManagerType managerType = null;

        // Convert the number entered by the user into a ManagerType enum
        switch (managerChoice) {
            case 1:
                managerType = ManagerType.SENIOR_MANAGER;
                break;
            case 2:
                managerType = ManagerType.TEAM_LEAD;
                break;
            case 3:
                managerType = ManagerType.EMPLOYEE;
                break;
            default:
                view.displayMessage("Invalid Manager Type.");
                return;
        }

        // Ask the user to enter a department that already exists
        String department = view.getTextInput(
                "Enter existing department: ");

        // Send the new employee details to EmployeeManager for validation
        boolean added = manager.addEmployee(
                nameParts[0],
                nameParts[1],
                managerType,
                department
        );

        // If the employee was added successfully, display the new record
        if (added) {
            view.displayMessage("\nNew employee record:");
            view.displayEmployees(
                    manager.getEmployees().subList(
                            manager.getEmployees().size() - 1,
                            manager.getEmployees().size()
                    )
            );
        }
    }

    // Create and display the employee Binary Tree
    private void createBinaryTree() {

        List<Employee> employees = manager.getEmployees();

        // Check that there are at least 20 employees before creating the tree
        if (employees.size() < 20) {
            view.displayMessage(
                    "At least 20 employees are required to create the tree.");
            return;
        }

        // Create an empty Binary Tree
        EmpBinaryTree tree = new EmpBinaryTree();

        // Insert every employee into the tree
        for (Employee employee : employees) {
            tree.insert(employee);
        }

        // Display the employees in level-order (top to bottom, left to right)
        tree.displayLevelOrder();

        // Display the total number of nodes and the height of the tree
        view.displayMessage("\nBinary Tree Statistics:");
        view.displayMessage("Total nodes: " + tree.countNodes());
        view.displayMessage("Tree height: " + tree.getHeight());
    }
}
