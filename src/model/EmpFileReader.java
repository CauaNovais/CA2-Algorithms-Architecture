package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//This class is responsible for reading employee records from the text file
public class EmpFileReader {

    // Reads the file and returns all valid employees in a list
    public static List<Employee> readEmployees(String filename) {

        // Create an empty list to store the employee objects
        List<Employee> employees = new ArrayList<>();

        // Open the file so it can be read line by line and closes the reader afterwards
        try (BufferedReader reader =
                new BufferedReader(new FileReader(filename))) {

            String line;

            // Skip the first line because it contains column headings
            reader.readLine();

            // Continue reading until there are no more lines in the file
            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1); //<- Separate the information using commas

                //each employee record should contain 9 fields
                if (data.length != 9) {
                    System.out.println("Skipping invalid record: " + line);
                    continue;
                }

                //it gets each employee detail from its position in the file
                // the trim() removes unnecessary spaces around the values
                String firstName = data[0].trim();
                String lastName = data[1].trim();
                String gender = data[2].trim();
                String email = data[3].trim();
                double salary = Double.parseDouble(data[4].trim());
                String department = data[5].trim();
                String position = data[6].trim();
                String jobTitle = data[7].trim();
                String company = data[8].trim();

                //Work out the manager type using the employee's job title
                ManagerType managerType =
                        determineManagerType(jobTitle);

                //Creation of a new Employee object using the info read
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

                //add the employee object to the list
                employees.add(employee);
            }

            //Display a message after the file has been read
            System.out.println("The file was read successfully!");
            System.out.println("Total employees loaded: " + employees.size());

            //catch errors if the file cant be read or salary is not a valid number
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading employee file: " + e.getMessage());
        }

        // Return the list
        return employees;
    }

    // Assigns a Manager Type based on the employee's job title
    private static ManagerType determineManagerType(String jobTitle) {

        //convert the job title to lowercase to make comparisons easier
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

        //Any other job title is classified as a regular employee
        return ManagerType.EMPLOYEE;
    }
}

