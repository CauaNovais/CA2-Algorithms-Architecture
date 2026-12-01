package model;

import java.util.List;

public class BinarySearch {

    // Searches for an employee by full name using recursion
    public static Employee search(List<Employee> employees, String name) {

        if (employees == null || name == null || name.trim().isEmpty()) {
            return null;
        }

        return binarySearch(employees, name.trim(), 0, employees.size() - 1);
    }

    // Recursive Binary Search method
    private static Employee binarySearch(
            List<Employee> employees, String name, int low, int high) {

        // The employee was not found
        if (low > high) {
            return null;
        }

        // Find the middle position
        int middle = low + (high - low) / 2;

        Employee middleEmployee = employees.get(middle);

        // Compare the searched name with the middle employee
        int comparison = name.compareToIgnoreCase(
                middleEmployee.getFullName());

        if (comparison == 0) {
            // Employee found
            return middleEmployee;
        }

        if (comparison < 0) {
            // Search the left half
            return binarySearch(employees, name, low, middle - 1);
        }

        // Search the right half
        return binarySearch(employees, name, middle + 1, high);
    }
}

