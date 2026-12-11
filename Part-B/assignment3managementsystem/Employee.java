/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

public abstract class Employee{
    
    //Variables for employee
    private String firstName;
    private String lastName;
    //String used for date of birth since this program does not sort by or manipulate date variable
    private String dob;
    private String employeeID;
    private String positionTitle;
    private String department;
    private String managerID;
    private double payRate;
    
    //Constructor for employee
    public Employee(String firstName, String lastName, String dob, String employeeID, String positionTitle, String department, String managerID, double payRate){
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.employeeID = employeeID;
        this.positionTitle = positionTitle;
        this.department = department;
        this.managerID = managerID;
        //Amount made per hour or per week (depending on employee type)
        this.payRate = payRate;
    }
    
    //Variable getters and setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public String getPositionTitle() {
        return positionTitle;
    }

    public void setPositionTitle(String positionTitle) {
        this.positionTitle = positionTitle;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getManagerID() {
        return managerID;
    }

    public void setManagerID(String managerID) {
        this.managerID = managerID;
    }

    public double getPayRate() {
        return payRate;
    }

    public void setPayRate(double payRate) {
        this.payRate = payRate;
    }
    
    
    //Print out employee information
    public void printEmployeeInformation(){
        System.out.println("Name:"+firstName+" "+lastName+" | DOB: "+dob+" | Employee ID: "+employeeID+" | Position: "+positionTitle+" | Department: "+department);
    }
    
    //Print out employee information for saving to text file
    public abstract String printEmployeeToFile();
    
    //Example of an abstract class, implemented in full time and part time employee classes
    public abstract double calculatePay();
    
    //Static binding example with the two getPaid methods
    public double getPaid(){
        return calculatePay();
    }
    
    public double getPaid(double bonus){
        double salary = calculatePay();
        salary = salary + bonus;
        return salary;
    }
    
    //Dynamic binding example, overidden by some subclasses
    public void reportsToManager(){
        System.out.println("Employee: "+firstName+" "+lastName+"'s reports to manager's employee ID is "+managerID);
    }
    
}
