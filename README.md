# CA2-Algorithms-Architecture

1.Class employee.java.
In this class it represents one employee in your Department Store system.
It stores the employee's personal and work information, such as their name, salary, department and manager type.

2.ManagerType.java 
An Enum that allows of set of values.
- SENIOR_MANAGER
- TEAM_LEAD
- EMPLOYEE

3.EmpFileReader.java
It will read the employee info from the file provided "Applicants_Form.txt" and convert the record in an Employee Object

What does QuickSort.java do?
It sorts your employees alphabetically using their full names.

4.Quick Sort works by choosing one employee as a pivot, then rearranging the list so that:
- Employees whose names come alphabetically before or equal to the pivot go to the left.
- Employees whose names come after the pivot go to the right.
- The same process is repeated recursively on the left and right sections.
(Used because I understood better and its more simple than the other methods for me)

5.EmpBinaryTree.java
This class creates and manages a Binary Tree containing employee records.

It has four main responsibilities:
1.Insert employees into the tree.
2.Display employees level by level.
3.Count the total number of nodes.
4.Calculate the height of the tree.

6.EmployeeNode.java
In this file each node will store:
- An Employee object.
- A reference to the left child.
- A reference to the right child.

7.BinarySearch.java
It searches for an employee using their full name.
Instead of checking every employee one by one, the Binary Search looks at the middle of the sorted list and decides which half to search next.

8.EmployeeManager.java
It has four main responsibilities:
1.Stores the employee records in an ArrayList.
2.Checks if a department exists.
3.It validates and adds new employees.
4.Provides access to the employee list.

9.EmpView.java
It has five main responsibilities:
1.Display the main menu.
2.Read the user's menu selection.
3.Receive text input, such as an employee's name.
4.Receive numeric input, such as the Manager Type selection.
5.Display employee records and messages.

10.EmpController.java
It has five main responsibilities:
1.Starts the application: Displays the menu repeatedly and waits for the user's choice.
2.Sorts employees: Calls QuickSort to arrange employees alphabetically and displays the first 20.
3.Searches employees: Sorts the list first, then calls BinarySearch to find an employee by full name.
4.Adds employees: Collects the employee's name, Manager Type and Department, then asks EmployeeManager to validate and add the record.
5.Creates a Binary Tree: Inserts employees into EmpBinaryTree, displays the tree in level-order and shows its height and total number of nodes.

11.MenuOption.java
it tells Java what each menu number means.

For example:
- 1 means Sort employees.
- 2 means Search employee.
- 3 means Add employee.
- 4 means Create employee binary tree.
- 5 means Exit.
Made as requested in the assignment 

