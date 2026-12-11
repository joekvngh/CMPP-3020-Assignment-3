/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

public class FullTimeEmployee extends Employee {
    //This program assumes all full time employees work 40 hours a week
    private double weeksPerYear;
    
    
    public FullTimeEmployee(String firstName, String lastName, String dob, String employeeID, String positionTitle, String department, String managerID, double payRate, double weeksPerYear) {
        super(firstName, lastName, dob, employeeID, positionTitle, department, managerID, payRate);
        this.weeksPerYear = weeksPerYear;
    }

    public double getWeeksPerYear() {
        return weeksPerYear;
    }

    public void setWeeksPerYear(double weeksPerYear) {
        this.weeksPerYear = weeksPerYear;
    }
    
    @Override
    public double calculatePay() {
        double salary = getPayRate() * (40*weeksPerYear);
        return salary;
    }
    
    @Override
    public void reportsToManager(){
        System.out.println("FullTimeEmployee: "+getFirstName()+" "+getLastName()+"'s reports to manager's employee ID is "+getManagerID());
    } 
    
    @Override
    public String printEmployeeToFile(){
        return("FULL_TIME_EMPLOYEE,"+getFirstName()+","+getLastName()+","+getDob()+","+getEmployeeID()+","+getPositionTitle()+","+getDepartment()+","+getManagerID()+","+getPayRate()+","+getWeeksPerYear());
    }
}
