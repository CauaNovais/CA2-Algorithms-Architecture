package model;

import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {

    // Stores all employees in memory
    private List<Employee> employees;

    // Constructor: starts with the existing employee records
    public EmployeeManager(List<Employee> employees) {
        this.employees = new ArrayList<>(employees);
    }

    // Checks whether a department already exists
    public boolean departmentExists(String department) {

        if (department == null || department.trim().isEmpty()) {
            return false;
        }

        for (Employee employee : employees) {
            if (employee.getDepartment().equalsIgnoreCase(
                    department.trim())) {
                return true;
            }
        }

        return false;
    }

    // Adds a new employee after validating the information
    public boolean addEmployee(String firstName, String lastName,
                               ManagerType managerType,
                               String department) {

        if (firstName == null || firstName.trim().isEmpty()
                || lastName == null || lastName.trim().isEmpty()) {
            System.out.println("Employee name cannot be empty.");
            return false;
        }

        if (managerType == null) {
            System.out.println("Invalid Manager Type.");
            return false;
        }

        if (!departmentExists(department)) {
            System.out.println("Department does not exist.");
            return false;
        }

        // Create the new employee
        Employee newEmployee = new Employee(
                firstName.trim(),
                lastName.trim(),
                "",
                "",
                0.0,
                department.trim(),
                "",
                managerType.toString(),
                "Department Store",
                managerType
        );

        employees.add(newEmployee);

        System.out.println("Employee added successfully!");
        return true;
    }

    // Returns all employees
    public List<Employee> getEmployees() {
        return employees;
    }

    // Displays newly added employee records
    public void displayEmployees() {
        System.out.println("\nEmployee Records:");

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}

