package model;

// An Enum containing the different employee management types
public enum ManagerType {

    SENIOR_MANAGER,
    TEAM_LEAD,
    EMPLOYEE;

    @Override
    public String toString() { //instead of "SENIOR_MANAGER" it will display "Senior Manager"

        // Check which manager type is being used
        switch (this) {
            case SENIOR_MANAGER:
                return "Senior Manager";

            case TEAM_LEAD:
                return "Team Lead";

            // If it is not one of the first two, return Employee
            default:
                return "Employee";
        }
    }
}
