/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

import java.util.*;

public class Manager extends FullTimeEmployee{
    //Contains an array list of directReports
    private final List<String> directReports = new ArrayList<>();
    private final String type = "MANAGER";
    
    public Manager(String firstName, String lastName, String dob, String employeeID, String positionTitle, String department, String managerID, double payRate, double weeksPerYear) {
        super(firstName, lastName, dob, employeeID, positionTitle, department, managerID, payRate, weeksPerYear);
    }

    public List<String> getDirectReports() {
        return directReports;
    }
    
    //Adds directReport to list
    public void addReport(String employeeID) throws InvalidDataException {
        //Check if employee ID is blank, throw custom error
        if (employeeID == null || employeeID.isBlank()){
            throw new InvalidDataException("Direct report employee ID cannot be blank");
        }
        //Check to ensure array directReports does not already contain employee ID then add ID to list
        else if(!directReports.contains(employeeID)){
            directReports.add(employeeID);
        }
    }
    
    @Override
    public void reportsToManager(){
        System.out.println("Manager: "+getFirstName()+" "+getLastName()+"'s reports to's employee ID is "+getManagerID());
        System.out.println(getFirstName()+" "+getLastName()+" has the following direct reports:");
        System.out.println(directReports);
    } 
    
    @Override
    public String printEmployeeToFile(){
        return("MANAGER,"+getFirstName()+","+getLastName()+","+getDob()+","+getEmployeeID()+","+getPositionTitle()+","+getDepartment()+","+getManagerID()+","+getPayRate()+","+getWeeksPerYear());
    }
    
}
