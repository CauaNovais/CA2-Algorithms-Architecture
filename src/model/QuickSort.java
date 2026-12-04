
package model;

import java.util.List;

public class QuickSort {

    // Sorts the employee list alphabetically by full name
    public static void sort(List<Employee> employees) {
        //No sorting is needed if the list is empty, null or has one employee
        if (employees == null || employees.size() < 2) {
            return;
        }

        //Start Quick Sort using the first and last positions of the list
        quickSort(employees, 0, employees.size() - 1);
    }

    // recursive method that sorts the list by dividing it into smaller sections
    private static void quickSort(List<Employee> employees, int low, int high) {

        //continue while the section contains at least two employees
        if (low < high) {
            int pivotIndex = partition(employees, low, high);

            // Sort the left side of the pivot
            quickSort(employees, low, pivotIndex - 1);

            // Sort the right side of the pivot
            quickSort(employees, pivotIndex + 1, high);
        }
    }

    // Divides the list around a pivot and returns its final position
    private static int partition(List<Employee> employees, int low, int high) {

        //use the last employee in the section as the pivot
        String pivot = employees.get(high).getFullName();

        int i = low - 1; // Tracks the position where the next smaller name should be placed
        //Compares each employee's full name with the pivot
        for (int j = low; j < high; j++) {

            // Check if the employee's name comes before or equals the pivot
            if (employees.get(j).getFullName()
                    .compareToIgnoreCase(pivot) <= 0) {

                i++;
                        
                // Swap the employees to put the smaller name in the correct section
                Employee temp = employees.get(i);
                employees.set(i, employees.get(j));
                employees.set(j, temp);
            }
        }

        // Place the pivot in its correct alphabetical position
        Employee temp = employees.get(i + 1);
        employees.set(i + 1, employees.get(high));
        employees.set(high, temp);

        return i + 1;// Return the final position of the pivot
    }
}

