/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReadFromFile implements Runnable {
    
    private final String filePath;
    private final LinkedList<Employee> employeeRecords;
    private boolean finishedWithoutErrors;
    private String statusMessage;
    
    public ReadFromFile(String filePath, LinkedList<Employee> employeeRecords){
        this.filePath = filePath;
        this.employeeRecords = employeeRecords;
        this.finishedWithoutErrors = false;
        this.statusMessage = "";
    }
    
    //Setters for status message, and successful file write check
    public boolean isFinishedWithoutErrors() {
        return finishedWithoutErrors;
    }

    public String getStatusMessage() {
        return statusMessage;
    }
    
    public LinkedList<Employee> getEmployeeRecords(){
        return employeeRecords;
    }
    
    @Override
    public void run() {
        LinkedList<Employee> recordsToRead = new LinkedList<Employee>();
        int lineNumber = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                Thread.sleep(1000);
                lineNumber++;
                String trimmedLine = currentLine.trim();
                if (trimmedLine.isEmpty()) {
                    continue;
                }
                try {
                    Employee parsedEmployee = employeeToRead(trimmedLine);
                    recordsToRead.add(parsedEmployee);
                    System.out.println("Read a line...");
                } catch (EmployeeDataException ex) {
                    System.out.println("ERROR on line " + lineNumber + ": " + ex.getMessage());
                    finishedWithoutErrors = false;
                }
            }
            synchronized (employeeRecords) {
                employeeRecords.clear();
                employeeRecords.addAll(recordsToRead);
            }
            finishedWithoutErrors = true;
            statusMessage = "Loaded "+recordsToRead.size()+" employee record(s) from "+filePath;
        } catch(IOException ex) {
            finishedWithoutErrors = false;
            statusMessage = "File read error on "+filePath+": "+ex.getMessage();
        } catch (InterruptedException ex) {
            finishedWithoutErrors = false;
            statusMessage = "Sleep interrupted"+ex.getMessage();
        }
    }
    
    //Attempts to parse line from text file into employee object
    public static Employee employeeToRead(String line) throws EmployeeDataException {
        String[] fields = line.split(",");
        //Checks for maximum 10 fields (instructor has the most at 10)
        if (fields.length < 10) {
            throw new EmployeeDataException("lineFormat", "Expected 10 comma-separated fields, got " + fields.length);
        }
        String recordType = fields[0].trim().toUpperCase();
        String firstName = fields[1].trim();
        String lastName = fields[2].trim();
        String DOB = fields[3].trim();
        String employeeID = fields[4].trim();
        String positionTitle = fields[5].trim();
        String department = fields[6].trim();
        String managerID = fields[7].trim();
        double payRate = 0;
        double workTime = 0;
        try {
            payRate = Double.parseDouble(fields[8].trim());
            workTime = Double.parseDouble(fields[9].trim());
        } catch (NumberFormatException ex) {
            throw new EmployeeDataException("numeric","ERROR - Numeric field could not be parsed: " + ex.getMessage());
        }
        if ("FULL_TIME_EMPLOYEE".equals(recordType)) {
            return new FullTimeEmployee(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime);
        } else if ("FULL_TIME_INSTRUCTOR".equals(recordType)) {
            return new Instructor(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime, true);
        } else if ("PART_TIME_INSTRUCTOR".equals(recordType)) {
            return new Instructor(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime, false);
        } else if ("PART_TIME_EMPLOYEE".equals(recordType)) {
            return new PartTimeEmployee(firstName, lastName, DOB, employeeID, positionTitle, department, managerID, payRate, workTime);
        } else if ("MANAGER".equals(recordType)) {
            return new Manager(firstName, lastName, DOB, employeeID, positionTitle, department, managerID,payRate, workTime);
        } else {
            throw new EmployeeDataException("recordType", "Unsupported employee record type: " + recordType);
        }
    }
    
}
