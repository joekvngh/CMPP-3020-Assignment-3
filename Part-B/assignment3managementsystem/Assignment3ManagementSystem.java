/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.Scanner;

public class Assignment3ManagementSystem {
    
    //Linked list that will hold all employee records for the duration of the program
    private static  LinkedList<Employee> employeeRecords = new LinkedList<Employee>();
    
    public static void main(String[] args){
        //Prompt user to enter file path of text file, for netbeans ide its: "src/assignment3managementsystem/employees.txt"
        Scanner inputScanner = new Scanner(System.in);
        System.out.print("Enter the sample employee data file path: ");
        String filePath = inputScanner.nextLine().trim();
        //Concurrency example, run file loading while seperate thread "monitors"
        ReadFromFile fileReader = new ReadFromFile(filePath, employeeRecords);
        Thread fileReaderThread = new Thread(fileReader);
        //Simple example monitor thread that prints every second for three seconds
        Thread backgroundMonitorThread = new Thread(new Runnable(){
            @Override
            public void run(){
                int i = 0;
                while(fileReaderThread.isAlive() && i < 3){
                    i++;
                    try {
                        Thread.sleep(1000);
                        System.out.println("Monitoring "+i);
                    } catch (InterruptedException ex) {
                        break;
                    }
                }
            }
        });
        fileReaderThread.start();
        backgroundMonitorThread.start();
        try {
            fileReaderThread.join();
            backgroundMonitorThread.join();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted while waiting for file to load.");
        }
        //Evaluates whether file load was successful
        if(!fileReader.isFinishedWithoutErrors()){
            System.out.println(fileReader.getStatusMessage());
            System.exit(-1);
        }
        //Populates manager's direct reports,  prints success message
        employeeRecords = fileReader.getEmployeeRecords();
        try {
            populateDirectReport();
        } catch (InvalidDataException ex) {
            System.out.print("Issue populating direct reports list");
            System.exit(-1);
        }
        System.out.println(fileReader.getStatusMessage());
        //Main menu, asks user to select option
        boolean userResponse = false;
        do {
            System.out.println("Welcome to the employee management system.");
            System.out.println("1. Add employee record");
            System.out.println("2. View employee record");
            System.out.println("3. View All employee records");
            System.out.println("4. Modify employee record");
            System.out.println("5. Remove employee record");
            System.out.println("6. Pay Employee");
            System.out.println("7. Reports To Lookup");
            System.out.println("8. Exit");
            String response = inputScanner.nextLine();
            //Using switch to process user input
            switch(response){
            case "1":
                addEmployeeRecord(inputScanner);
                break;
            case "2":
                viewEmployeeRecord(inputScanner);
                break;
            case "3":
                viewAllEmployees();
                break;
            case "4":
                modifyEmployeeRecord(inputScanner);
                break;
            case "5":
                deleteEmployeeRecord(inputScanner, filePath);
                break;
            case "6":
                payEmployee(inputScanner);
                break;
            case "7":
                viewReportsTo(inputScanner);
                break;
            case "8":
                userResponse = true;
                WriteToFile saveToFile = new WriteToFile(filePath,employeeRecords);
                //Write to file method cappable of conccurency (implements runable) but not utilized in the current version of program (already demonstrated with reader)
                saveToFile.run();
                break;
            default:
                System.out.println("Invalid input, please try again.");
            }
        }while (!userResponse);    
        System.out.println("Thank you for using the program.");
    //End of program
        
    }
    
    //Allows user to add employee, checks for invalid inputs
    private static void addEmployeeRecord(Scanner scanner) {
        try {
            System.out.print("Employee Type (FULL_TIME, PART_TIME, FULL_TIME_INSTRUCTOR, PART_TIME_INSTRUCTOR, MANAGER): ");
            String recordType = scanner.nextLine().trim().toUpperCase();
            if(!recordType.matches("FULL_TIME|PART_TIME|FULL_TIME_INSTRUCTOR|PART_TIME_INSTRUCTOR|MANAGER")){
                System.out.println("Error, employee type can only be on of the listed types (case sensitive), add employee terminated, please try again");
                return;
            }
            System.out.print("Employee ID: ");
            String employeeID = scanner.nextLine().trim();
            if (findEmployeeByID(employeeID) != null) {
                throw new EmployeeDataException("employeeId", "An employee with ID " + employeeID + " already exists.");
            }
            else if(!employeeID.matches("\\d{5}")){
                System.out.println("Error, employee ID must be 5 numbers, add employee terminated, please try again");
                return;
            }
            System.out.print("First name: ");
            String firstName = scanner.nextLine().trim();
            if(!firstName.matches("[A-Za-z]+")){
                System.out.println("Error, name must only contain letters (no spaces), add employee terminated, please try again");
                return;
            }
            System.out.print("Last name: ");
            String lastName = scanner.nextLine().trim();
            if(!lastName.matches("[A-Za-z]+")){
                System.out.println("Error, name must only contain letters (no spaces), add employee terminated, please try again");
                return;
            }
            System.out.print("Date of Birth (YYYY-MM-DD): ");
            String DOB = scanner.nextLine().trim();
            if(!DOB.matches("\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])")){
                System.out.println("Error, date must be formated YYYY-MM-DD");
                return;
            }
            String department;
            //Enforcing hierchy 
            if(recordType.matches("MANAGER")){
                System.out.print("Department (PAYROLL, STAFF, ADMINISTRATION, IT): ");
                department = scanner.nextLine().trim().toUpperCase();
                if(!department.matches("PAYROLL|STAFF|ADMINISTRATION|IT")){
                    System.out.println("Error, employee must be a part of one of the listed departments, add employee terminated, please try again");
                    return;
                }
            }else if(recordType.matches("FULL_TIME")){
                System.out.print("Department (PAYROLL, STAFF): ");
                department = scanner.nextLine().trim().toUpperCase();
                if(!department.matches("PAYROLL|STAFF")){
                    System.out.println("Error, employee must be a part of one of the listed departments, add employee terminated, please try again");
                    return;
                }
            }else if(recordType.matches("PART_TIME")){
                department = "STAFF";
            }else if(recordType.matches("FULL_TIME_INSTRUCTOR")){
                    department = "IT";
            }else if(recordType.matches("PART_TIME_INSTRUCTOR")){
                    department = "IT";
            }else{
                System.out.println("Error, issue with department");
                return;
            }
            
            
            String positionTitle;
            if(recordType.matches("MANAGER")){
                positionTitle = "Manager";
            }else{
                System.out.print("Position Title: ");
                positionTitle = scanner.nextLine().trim();
                if(!positionTitle.matches("(?i)(?!manager$)[^,]+")){
                    System.out.println("Error, employee can not be a manager if they do not have a manager role");
                    return;
                }    
            }
            System.out.print("Manager ID (or NONE): ");
            String managerID = scanner.nextLine().trim();
            if(!managerID.matches("\\d{5}|NONE")){
                System.out.println("Error, managerID must be either 5 digits or NONE (case sensitive)");
                return;
            }
            System.out.print("Pay Rate");
            double payRate = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Hours Worked / Weeks Per Year: ");
            double workTime = Double.parseDouble(scanner.nextLine().trim());
            
            

            if ("FULL_TIME_EMPLOYEE".equals(recordType)) {
                FullTimeEmployee createdEmployee = new FullTimeEmployee(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime);
                employeeRecords.addLast(createdEmployee);
            } else if ("FULL_TIME_INSTRUCTOR".equals(recordType)) {
                Instructor createdEmployee = new Instructor(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime, true);
                employeeRecords.addLast(createdEmployee);
            } else if ("PART_TIME_INSTRUCTOR".equals(recordType)) {
                Instructor createdEmployee = new Instructor(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime, false);
                employeeRecords.addLast(createdEmployee);
            } else if ("PART_TIME_EMPLOYEE".equals(recordType)) {
                PartTimeEmployee createdEmployee =  new PartTimeEmployee(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime);
                employeeRecords.addLast(createdEmployee);
            } else if ("MANAGER".equals(recordType)) {
                Manager createdEmployee = new Manager(firstName, lastName, DOB, employeeID, positionTitle, department, managerID,payRate, workTime);
                employeeRecords.addLast(createdEmployee);
            } else {
                throw new EmployeeDataException("recordType", "Unsupported employee record type: " + recordType);
            }
            System.out.println("Employee added");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: Invalid number value (" + ex.getMessage() + ").");
        } catch (EmployeeDataException ex) {
            System.out.println("Validation Error [" + ex.getInvalidFieldName() + "]: " + ex.getMessage());
        }
    }
    
    //Prompts user to edit various employee fields
    private static void modifyEmployeeRecord(Scanner scanner) {
        System.out.print("Enter Employee ID to modify: ");
        String targetId = scanner.nextLine().trim();
        Employee targetEmployee = findEmployeeByID(targetId);

        if (targetEmployee == null) {
            System.out.println("Employee not found with ID: " + targetId);
            return;
        }

        try {
            System.out.print("First Name [" + targetEmployee.getFirstName() + "]: ");
            String firstNameInput = scanner.nextLine().trim();
            if (firstNameInput.matches("[A-Za-z]+")) {
                targetEmployee.setFirstName(firstNameInput);
            }else{
                System.out.println("First Name was not changed");
            }

            System.out.print("Last Name [" + targetEmployee.getLastName() + "]: ");
            String lastNameInput = scanner.nextLine().trim();
            
            if (lastNameInput.matches("[A-Za-z]+")) {
                targetEmployee.setLastName(lastNameInput);
            }else{
                System.out.println("Last Name was not changed");
            }

            System.out.print("Date of Birth [" + targetEmployee.getDob() + "]: ");
            String dobInput = scanner.nextLine().trim();
            if (dobInput.matches("\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])")) {
                targetEmployee.setDob(dobInput);
            }else{
                System.out.println("DOB has not changed");
            }
            
            
            String positionInput;
            if(targetEmployee.getPositionTitle().matches("Manager")){
                positionInput = "Manager";
            }else{
                System.out.print("Position Title [" + targetEmployee.getPositionTitle() + "]: ");
                positionInput = scanner.nextLine().trim();
                if(!positionInput.matches("(?i)(?!manager$)[^,]*")){
                    System.out.println("Error, employee can not be a manager if they do not have a manager role");
                    return;
                }else if (!positionInput.isEmpty()) {
                    targetEmployee.setPositionTitle(positionInput);
                }
            }

            System.out.print("Manager ID [" + targetEmployee.getManagerID() + "]: ");
            String managerInput = scanner.nextLine().trim();
            if(!managerInput.matches("(?:\\\\d{5}|NONE)?")){
                System.out.println("Error, managerID must be either 5 digits or NONE (case sensitive)");
                return;
            }
            if (!managerInput.isEmpty()) {
                
                targetEmployee.setManagerID(managerInput);
            }

            System.out.println("Updated record: ");
            targetEmployee.printEmployeeInformation();
        } catch (DateTimeParseException ex) {
            System.out.println("Error: Invalid date format.");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: Invalid department name.");
        }
}
    //Calls getPaid methods, example of static binding
    private static void payEmployee(Scanner scanner) {
        System.out.print("Enter Employee ID to pay: ");
        String targetId = scanner.nextLine().trim();
        Employee targetEmployee = findEmployeeByID(targetId);

        if (targetEmployee == null) {
            System.out.println("No employee found with ID: " + targetId);
            return;
        }

        try {
            System.out.print("Optional bonus amount (press Enter for 0.0): ");
            String bonusInput = scanner.nextLine().trim();
            double paymentResult;
            if (bonusInput.isEmpty()) {
                //Calls static binding overload, getPaid
                paymentResult = targetEmployee.getPaid();
            } else {
                double bonusAmount = Double.parseDouble(bonusInput);
                //Calls static binding overload, getPaid(double)
                paymentResult = targetEmployee.getPaid(bonusAmount);
            }
            System.out.println("What we owe "+targetEmployee.getFirstName()+" "+targetEmployee.getLastName());
            System.out.println(paymentResult);
        } catch (NumberFormatException ex) {
            System.out.println("Error: Bonus amount must be a valid number.");
        }
    }
    
    //Views reports to for chosen employeeID, additionally displays direct reports if they are a manager
    private static void viewReportsTo(Scanner scanner) {
        System.out.print("Enter Employee ID for information on Reports To manager: ");
        String lookupId = scanner.nextLine().trim();
        Employee employeeInput = findEmployeeByID(lookupId);
        if (employeeInput == null) {
            System.out.println("No employee found with ID: " + lookupId);
            return;
        }
        // Dynamic binding example, invokes overridden reportToManager()
        employeeInput.reportsToManager();
    }
    
    //View employee record
    private static void viewEmployeeRecord(Scanner scanner) {
        System.out.print("Enter Employee ID: ");
        String targetId = scanner.nextLine().trim();
        Employee foundEmployee = findEmployeeByID(targetId);

        if (foundEmployee == null) {
            System.out.println("No employee found with ID: " + targetId);
        } else {
            foundEmployee.printEmployeeInformation();
        }
    }
    //Remove employee record from linked list
    private static void deleteEmployeeRecord(Scanner scanner, String filePath) {
        System.out.print("Enter Employee ID to delete: ");
        String targetId = scanner.nextLine().trim().toUpperCase();
        boolean removed = false;

            for (int index = 0; index < employeeRecords.size(); index++) {
                Employee current = employeeRecords.get(index);
                if (current.getEmployeeID().equalsIgnoreCase(targetId)) {
                    employeeRecords.remove(index);
                    removed = true;
                    break;
                }
            }

        if (removed) {
            System.out.println("Deleted employee with ID: " + targetId);
        } else {
            System.out.println("No employee found with ID: " + targetId);
        }
    }
    //Iterate through linked list to find employee by ID
    private static Employee findEmployeeByID(String targetID) {
        if (targetID == null) {
            return null;
        }
        for (Employee employeeCheck : employeeRecords) {
            if (employeeCheck.getEmployeeID().equalsIgnoreCase(targetID.trim())) {
                    return employeeCheck;
            }
        }
        return null;
    }
    
    //Calls student print method for each student in the linked list
    private static void viewAllEmployees(){
        System.out.println("#List of All Employees#");
        System.out.println("--------------------------------------");
        for(int i = 0; i < employeeRecords.size(); i++){
            System.out.println("Employee #"+ (i+1));
            System.out.println("--------------------------------------");
            employeeRecords.get(i).printEmployeeInformation();
            System.out.println("--------------------------------------");
        }
    }
    
    //Iterates through linked list finding managers and populating their direct reports arrays
    private static void populateDirectReport() throws InvalidDataException {
        for (Employee employeeCheck : employeeRecords) {
            if (employeeCheck.getPositionTitle().equalsIgnoreCase("MANAGER")) {
                for(int i = 0; i < employeeRecords.size(); i++){
                    if(employeeRecords.get(i).getManagerID() == null ? employeeCheck.getEmployeeID() == null : employeeRecords.get(i).getManagerID().equals(employeeCheck.getEmployeeID())){
                    ((Manager)employeeCheck).addReport(employeeRecords.get(i).getEmployeeID());
                    }
                }
            }
        }
    }
}
