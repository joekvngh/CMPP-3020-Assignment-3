/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;

//Implements runnable interface
public class WriteToFile implements Runnable {
    
    private final String filePath;
    private final LinkedList<Employee> employeeRecords;
    private boolean finishedWithoutErrors;
    private String statusMessage;
    
    public WriteToFile(String filePath, LinkedList<Employee> employeeRecords){
        this.filePath = filePath;
        this.employeeRecords = employeeRecords;
        this.finishedWithoutErrors = false;
        this.statusMessage = "";
    }
    
    //Just setters for status message, and successful file write
    public boolean isFinishedWithoutErrors() {
        return finishedWithoutErrors;
    }

    public String getStatusMessage() {
        return statusMessage;
    }
    
    @Override
    public void run(){
        LinkedList<Employee> RecordsToFile = new LinkedList<Employee>();
        synchronized (RecordsToFile) {
            RecordsToFile.addAll(employeeRecords);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Employee employeeToFile : RecordsToFile) {
                writer.write(employeeToFile.printEmployeeToFile());
                writer.newLine();
            }
            finishedWithoutErrors = true;
            statusMessage = "Saved " + RecordsToFile.size() + " employee record(s) to " + filePath;
        } catch (IOException ex) {
            finishedWithoutErrors = false;
            statusMessage = "File write error on " + filePath + ": " + ex.getMessage();
        }
    }
    
}
