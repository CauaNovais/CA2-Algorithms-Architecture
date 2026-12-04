package controller;

public enum MenuOption {

    //Each option with a number and a description
    SORT(1, "Sort employees"),
    SEARCH(2, "Search employee"),
    ADD_RECORDS(3, "Add employee"),
    CREATE_BINARY_TREE(4, "Create employee binary tree"),
    EXIT(5, "Exit");

    //store the number and description of each menu option
    private final int number;
    private final String description;

    // Constructor: assigns a number and description to each option
    MenuOption(int number, String description) {
        this.number = number;
        this.description = description;
    }

    public int getNumber() {
        return number;
    }

    public String getDescription() {
        return description;
    }

    // Find the menu option selected by the user
    public static MenuOption fromNumber(int number) {

        // check all the available menu options
        for (MenuOption option : MenuOption.values()) {
            if (option.getNumber() == number) {
                return option;
            }
        }

        return null;
    }
}

