/*
 * CMPP-3020 Assignment 3 - Creating an Employee Management System
 */
package assignment3managementsystem;

//Custom exception thrown for invalid employee data
public class EmployeeDataException extends Exception {
    private final String invalidFieldName;
    
    public EmployeeDataException(String invalidFieldName, String message){
        super(message);
        this.invalidFieldName = invalidFieldName;
    }
    
    public String getInvalidFieldName(){
        return invalidFieldName;
    }
    
}
