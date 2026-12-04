import java.util.List;

import model.Employee;
import model.EmpFileReader;
import controller.EmpController;

public class main {

    public static void main(String[] args) {

        System.out.println("DEPT STORE EMPLOYEE SYSTEM");

        // Read employee information from the text file
        List<Employee> employees =
                EmpFileReader.readEmployees("../Applicants_Form.txt");

        // Check whether employees were loaded
        if (employees.isEmpty()) {
            System.out.println("No employee records were loaded.");
            return;
        }

        // Create the controller and start the application
        EmpController controller = new EmpController(employees);

        controller.start();
    }
}
