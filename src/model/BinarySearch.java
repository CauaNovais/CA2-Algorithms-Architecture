package model;

import java.util.List;

//Binary Search algorithm
public class BinarySearch {

    // Public method used to search for an employee by their full name
    public static Employee search(List<Employee> employees, String name) {
        //check if the list and search name are valid
        if (employees == null || name == null || name.trim().isEmpty()) {
            return null;
        }
        // Start searching from the first to the last position
        return binarySearch(employees, name.trim(), 0, employees.size() - 1);
    }

    //Binary Search method: searches through the sorted employee list
    private static Employee binarySearch(
            List<Employee> employees, String name, int low, int high) {

        //If the starting position passes the ending position, the employee was not found
        if (low > high) {
            return null;
        }

        //Find the middle position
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

