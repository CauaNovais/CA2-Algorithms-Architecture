package model;

public enum ManagerType {

    SENIOR_MANAGER,
    TEAM_LEAD,
    EMPLOYEE;

    @Override
    public String toString() {
        switch (this) {
            case SENIOR_MANAGER:
                return "Senior Manager";

            case TEAM_LEAD:
                return "Team Lead";

            default:
                return "Employee";
        }
    }
}
