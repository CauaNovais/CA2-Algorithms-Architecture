package model;

public class Employee {

    // Employee personal information
    private String firstName;
    private String lastName;
    private String gender;
    private String email;

    // Employee work information
    private double salary;
    private String department;
    private String position;
    private String jobTitle;
    private String company;

    // Manager classification
    private ManagerType managerType;

    // Constructor: receives all employee information
    public Employee(String firstName, String lastName,
                    String gender, String email,
                    double salary, String department,
                    String position, String jobTitle,
                    String company, ManagerType managerType) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.email = email;
        this.salary = salary;
        this.department = department;
        this.position = position;
        this.jobTitle = jobTitle;
        this.company = company;
        this.managerType = managerType;
    }

    // Returns the employee's full name
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDepartment() {
        return department;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompany() {
        return company;
    }

    public double getSalary() {
        return salary;
    }

    public ManagerType getManagerType() {
        return managerType;
    }

    // Displays employee information
    @Override
    public String toString() {
        return "Name: " + getFullName()
                + " | Manager Type: " + managerType
                + " | Department: " + department
                + " | Job Title: " + jobTitle;
    }
}
