package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmpFileReader {

    public static List<Employee> readEmployees(String filename) {

        List<Employee> employees = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(filename))) {

            String line;

            // Skip the first line because it contains column headings
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                // Each employee record should contain 9 fields
                if (data.length != 9) {
                    System.out.println("Skipping invalid record: " + line);
                    continue;
                }

                String firstName = data[0].trim();
                String lastName = data[1].trim();
                String gender = data[2].trim();
                String email = data[3].trim();
                double salary = Double.parseDouble(data[4].trim());
                String department = data[5].trim();
                String position = data[6].trim();
                String jobTitle = data[7].trim();
                String company = data[8].trim();

                ManagerType managerType =
                        determineManagerType(jobTitle);

                Employee employee = new Employee(
                        firstName,
                        lastName,
                        gender,
                        email,
                        salary,
                        department,
                        position,
                        jobTitle,
                        company,
                        managerType
                );

                employees.add(employee);
            }

            System.out.println("File read successfully!");
            System.out.println("Total employees loaded: " + employees.size());

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading employee file: " + e.getMessage());
        }

        return employees;
    }

    // Assigns a Manager Type based on the employee's job title
    private static ManagerType determineManagerType(String jobTitle) {

        String title = jobTitle.trim().toLowerCase();

        if (title.contains("senior manager")
                || title.contains("head manager")
                || title.equals("manager")) {
            return ManagerType.SENIOR_MANAGER;
        }

        if (title.contains("team lead")
                || title.contains("assistant manager")) {
            return ManagerType.TEAM_LEAD;
        }

        return ManagerType.EMPLOYEE;
    }
}

