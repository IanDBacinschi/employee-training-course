/*
 * File Name: TrainingCourses
 * Author: Ian-David Bacinschi
 * Student number: C23378986
 * Description of class: 
 * 
 */

package application;

import java.util.Scanner;
import util.LinkedList;

public class TrainingCourses {
    LinkedList<Employee> list; // Linked list of employees

    public TrainingCourses() {
        list = new LinkedList<>();
        inputEmployees();
        displayEmployees();
    }

    // Method to input employees
    public void inputEmployees() {
        Scanner scanner = new Scanner(System.in);
        int nEmp = empAmount();

        for (int i = 0; i < nEmp; i++) {
            System.out.println("\nEntering details for Employee " + (i + 1) + ":");

            menu();  // Call menu to get employee details
        }
    }

    // Menu for adding an employee
    public void menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Employee Number: ");
        String eNum = scanner.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        int exp = yearInput();  // Get years of experience
        if (exp == -1) {
            return; // Skip adding this employee and return to menu
        }

        String tCourse = getCourseName();  // Get training course name

        Employee emp = new Employee(eNum, name, tCourse, exp);
        list.add(emp);
        System.out.println("Employee added successfully!");
    }

    // Get training course name
    public String getCourseName() {
        Scanner scanner = new Scanner(System.in);

        String tCourse = "";
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter Employee Training Course (must start with 'FOOD'): ");
            tCourse = scanner.nextLine();

            if (tCourse.toUpperCase().startsWith("FOOD")) {
                valid = true;
            } else {
                System.out.println("Invalid course name. The course name must start with 'FOOD'. Please try again.");
            }
        }

        return tCourse;
    }

    // Get years of experience with input validation
    public int yearInput() {
        int exp = yearsWorked();  // Get years of experience

        // If invalid experience, ask the user if they want to add another employee
        if (exp == -1) {
            System.out.println("Invalid experience, skipping this employee.");
            Scanner scanner = new Scanner(System.in);
            
            System.out.println("Would you like to add another employee? (Y/N)");
            String response = scanner.nextLine();

            // If the user chooses to add more employees, call the menu method again
            if (response.equalsIgnoreCase("Y")) {
                return -1;  // Return -1 to indicate invalid input and continue with the loop
            } else {
                System.out.println("Returning to menu.");
                return -1;  // Return -1 to skip this employee and exit the loop
            }
        }

        // Return valid experience if input is correct
        return exp;
    }
    // Method to get years of experience and validate input
    public int yearsWorked() {
        Scanner scanner = new Scanner(System.in);

        int exp = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter Years of Experience: ");
            
            // Check if input is an integer
            if (scanner.hasNextInt()) {
                exp = scanner.nextInt();
                scanner.nextLine(); // Clear buffer

                // Check if experience is valid (e.g., 5 or more)
                if (exp < 5) {
                    System.out.println("Invalid experience (must be 5 or more years).");
                    return -1; // Return -1 for invalid experience
                }

                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a valid number for years of experience.");
                scanner.nextLine(); // Clear invalid input
                return -1; // Return -1 for invalid input
            }
        }
        return exp;
    }

    public void deleteCourses(){
    	Scanner scanner = new Scanner(System.in);
    	
    	if (list.isEmpty()) {
            System.out.println("No courses to display.");
            addingMore();  // Ask if the user wants to add more employees
                        
        }
    	String choose = "stay";
    	int index = 0;
    	while(!choose.equalsIgnoreCase("leave")){
    	if (!list.isEmpty()){
    		System.out.println("\nInput Course You Wish To Delete People Of:");
    		String course = scanner.nextLine();
    		    		
    		if (course.equalsIgnoreCase(list.get(index).getTCourse())){
    			System.out.println((list.get(index).getName()));
    			list.remove(list.get(index));
    			System.out.println("\nAll Employees From "+ course +" Have Been Removed.");
    			
    			System.out.println("\nWould you like to stay or remove other employees? (stay/leave)");
    			choose = scanner.nextLine();
    			//menu();
    		}
    		else 
    			System.out.println("There Appears To Be No Such Course.");
    			//menu();
    			
    		
    	}
    	index++;	
    	}
    	displayEmployees();
    }
    
    // Method to display all employees
    public void displayEmployees() {
        Scanner scanner = new Scanner(System.in);

        if (list.isEmpty()) {
            System.out.println("No employees to display.");
            addingMore();  // Ask if the user wants to add more employees
        }

        if (!list.isEmpty()) {
            System.out.println("\nEmployees currently on the training courses:");
            System.out.println(list.toString());

            System.out.println("Would you like to Delete all employees of a course, Add more employees, Remove an employee, or Stop? (D/A/R/S)");
            String hm = scanner.nextLine();

            if (hm.equalsIgnoreCase("D")) {
                // Implement displayCourse() 
            	deleteCourses();
            }

            if (hm.equalsIgnoreCase("A")) {
                menu(); // Add another employee
            }

            if (hm.equalsIgnoreCase("R")) {
                removeEmployee();
            }

            if (hm.equalsIgnoreCase("S")) {
                System.out.println("Goodbye!");
            }
        }
    }

    public void removeEmployee(){
    	Scanner scanner = new Scanner(System.in);

        System.out.println("Input the employee or the course you want to remove employees from: (A/B)");
    }
    
    // Method to ask if the user wants to add more employees
    public String addingMore() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Would you like to add more employees? (Y/N)");
        String check = scanner.nextLine();

        if (check.equalsIgnoreCase("Y")) {
            inputEmployees();  // Call inputEmployees again to add more
        } else {
            System.out.println("Goodbye!");
        }

        return check;
    }

    // Method to get the number of employees to add
    public int empAmount() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of employees to add (max 10): ");
        int nEmp = scanner.nextInt();
        while (nEmp < 1 || nEmp > 10) {
            System.out.println("Error: Enter a number between 1 and 10.");
            System.out.print("Enter the number of employees (max 10): ");
            nEmp = scanner.nextInt();
        }
        scanner.nextLine(); // Clear the buffer
        return nEmp;
    }

    // Main method
    public static void main(String[] args) {
        new TrainingCourses();  // Start the program
    }
}