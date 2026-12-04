
package view;

import java.util.Scanner;
import model.Employee;

public class EmpView {

    //to receive input from the keyboard
    private Scanner scanner;

    //Constructor: creates the Scanner when the View is created
    public EmpView() {
        scanner = new Scanner(System.in);
    }

    // Display the main menu
    public void displayMenu() {

        System.out.println("    DEPT STORE SYSTEM");
        System.out.println("--------------------------------");
        System.out.println("1. Sort employees");
        System.out.println("2. Search employee");
        System.out.println("3. Add employee");
        System.out.println("4. Create employee binary tree");
        System.out.println("5. Exit\n");
        System.out.print("Enter your choice: ");
    }

    // Read the user's menu choice
    public int getMenuChoice() {
    while (!scanner.hasNextInt()) {
        System.out.println("Please enter a valid number.");
        scanner.next();
        System.out.print("Enter your choice: ");
         }

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume the Enter key
        return choice;
    }

    // Read a text value from the user
    public String getTextInput(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    // Display one employee
    public void displayEmployee(Employee employee) {
        System.out.println(employee);
    }

    // Display a list of employees
    public void displayEmployees(java.util.List<Employee> employees) {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    // Display a message received from the controller
    public void displayMessage(String message) {
        System.out.println(message);
    }

    // Read an integer, for example Manager Type selection
    public int getIntegerInput(String message) {
        System.out.print(message);

        // Keep asking until the user enters a valid integer
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
            System.out.print(message);
        }

        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}

