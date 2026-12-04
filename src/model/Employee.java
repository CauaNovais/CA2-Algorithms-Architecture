package model;

//In this class it represents an employee in the department store
public class Employee {

    //Variables used to store the employee's personal information
    private String firstName;
    private String lastName;
    private String gender;
    private String email;

    // Variables used to store the employee's work details
    private double salary;
    private String department;
    private String position;
    private String jobTitle;
    private String company;

    // Stores the employee's management level using the ManagerType enum
    private ManagerType managerType;

    // The constructor to create an employee with all their info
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

    //It combines the first and last name to return the employee's full name
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Getter methods allow other classes to access employee information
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

    //Returns the employee informations in a readable format when displayed
    @Override //Indicates that this method replaces the inherited version from Java's Object class.
    public String toString() {
        return "Name: " + getFullName()
                + " | Manager Type: " + managerType
                + " | Department: " + department
                + " | Job Title: " + jobTitle;
    }
}
