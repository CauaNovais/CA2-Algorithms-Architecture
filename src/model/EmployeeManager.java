package model;

import java.util.ArrayList;
import java.util.List;

//This class manages the employee records in the system
public class EmployeeManager {

    //List used to store all employee objects
    private List<Employee> employees;

    // Constructor: receives the existing employees and creates a copy of the list
    public EmployeeManager(List<Employee> employees) {
        this.employees = new ArrayList<>(employees);
    }

    // Checks whether a department already exists
    public boolean departmentExists(String department) {

        //Reject empty or null department names
        if (department == null || department.trim().isEmpty()) {
            return false;
        }

        //go thru the employee list and check their departments
        for (Employee employee : employees) {
            //Compare department names without considering uppercase or lowercase
            if (employee.getDepartment().equalsIgnoreCase(department.trim())) {
                return true;
            }
        }

        //false if the department was not found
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

        //Create a new Employee object using the information provided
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
                // the "" is for the email, position, and job title which are not provided in this method
        );

        //add the new employee to the existing employee list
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

