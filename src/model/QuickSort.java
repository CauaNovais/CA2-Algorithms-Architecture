
package model;

import java.util.List;

public class QuickSort {

    // Sorts the employee list alphabetically by full name
    public static void sort(List<Employee> employees) {
        if (employees == null || employees.size() < 2) {
            return;
        }

        quickSort(employees, 0, employees.size() - 1);
    }

    // Recursive Quick Sort method
    private static void quickSort(List<Employee> employees, int low, int high) {

        if (low < high) {
            int pivotIndex = partition(employees, low, high);

            // Sort the left side of the pivot
            quickSort(employees, low, pivotIndex - 1);

            // Sort the right side of the pivot
            quickSort(employees, pivotIndex + 1, high);
        }
    }

    // Places employees in the correct position around the pivot
    private static int partition(List<Employee> employees, int low, int high) {

        String pivot = employees.get(high).getFullName();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (employees.get(j).getFullName()
                    .compareToIgnoreCase(pivot) <= 0) {

                i++;

                Employee temp = employees.get(i);
                employees.set(i, employees.get(j));
                employees.set(j, temp);
            }
        }

        Employee temp = employees.get(i + 1);
        employees.set(i + 1, employees.get(high));
        employees.set(high, temp);

        return i + 1;
    }
}

