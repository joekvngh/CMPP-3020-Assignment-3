/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

public class PartTimeEmployee extends Employee {
    //Part time employees just record hours worked
    private double hoursWorked;

    public PartTimeEmployee(String firstName, String lastName, String dob, String employeeID, String positionTitle, String department, String managerID, double payRate, double hoursWorked) {
        super(firstName, lastName, dob, employeeID, positionTitle, department, managerID, payRate);
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public void setHoursWorked(double hoursWorked) {
        this.hoursWorked = hoursWorked;
    }
    
    @Override
    public double calculatePay() {
        double wages = getPayRate() * hoursWorked;
        return wages; 
    }
    
    @Override
    public void reportsToManager(){
        System.out.println("PartTimeEmployee: "+getFirstName()+" "+getLastName()+"'s reports to manager's employee ID is "+getManagerID());
    }

    @Override
    public String printEmployeeToFile(){
        return("PART_TIME_EMPLOYEE,"+getFirstName()+","+getLastName()+","+getDob()+","+getEmployeeID()+","+getPositionTitle()+","+getDepartment()+","+getManagerID()+","+getPayRate()+","+getHoursWorked());
    }
    
    
    
}
