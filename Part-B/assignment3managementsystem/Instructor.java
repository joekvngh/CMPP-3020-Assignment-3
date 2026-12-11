/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

//Instructor extends employee because instructors can be both full time and part time
public class Instructor extends Employee {
    private double workTime;
    private boolean isFullTime;
    
    public Instructor(String firstName, String lastName, String dob, String employeeID, String positionTitle, String department, String managerID, double payRate, double workTime, boolean isFullTime) {
        super(firstName, lastName, dob, employeeID, positionTitle, department, managerID, payRate);
        this.workTime = workTime;
        this.isFullTime = isFullTime;
    }

    public double getWorkTime() {
        return workTime;
    }

    public void setWorkTime(double workTime) {
        this.workTime = workTime;
    }
    
    @Override
    public double calculatePay() {
        if(isFullTime){
            double salary = getPayRate() * (40*workTime);
            return salary;
        }
        else{
            double wages = getPayRate() * workTime;
            return wages; 
        }
    }

    @Override
    public String printEmployeeToFile() {
        if(isFullTime){
             return("FULL_TIME_INSTRUCTOR,"+getFirstName()+","+getLastName()+","+getDob()+","+getEmployeeID()+","+getPositionTitle()+","+getDepartment()+","+getManagerID()+","+getPayRate()+","+getWorkTime());
        }
        else{
             return("PART_TIME_INSTRUCTOR,"+getFirstName()+","+getLastName()+","+getDob()+","+getEmployeeID()+","+getPositionTitle()+","+getDepartment()+","+getManagerID()+","+getPayRate()+","+getWorkTime());
        }
    }
    
    @Override
    public void reportsToManager(){
        System.out.println("Instructor: "+getFirstName()+" "+getLastName()+"'s reports to manager's employee ID is "+getManagerID());
    } 
    
}
