CMPP-3020-Assignment-3
================================
INFORMATION
================================

PART B

The source code for part b is located in Part_b/assignmnet3managemnetsystem. In total, there are ten java files and one example text file. Assignmnet3ManagemnetSystem.java contains the main method.

To build the program (requires jdk), download the github repository and open a terminal window/command prompt in the folder containing the assignment3managementsystem folder. Type "javac assignment3managementsystem/Assignment3ManagementSystem.java" into your terminal window/command prompt to generate the class files. 
To run the compiled program, type "java assignment3managementsystem/Assignment3ManagemnetSystem"
When prompted to enter the name of a text file, type "assignment3managementsystem/employees.txt"

A PDF document with screenshots of a sample of test cases is located in Part-B/testCase.

Location for some of Part-B's requirements:
Inheritance - Manager and instructor class both extend the Employee class or one of its children.
Encapsulation - All classes use private variables and getter and setter methods.
Abstraction - Employee is an abstract class with a couple of abstract methods (ex. calculatePay)
Polymorphism - the reportsToManager method in the Employee class is overridden in it's child classes
Binding - the getPaid methods in the Employee class demonstrate static binding
Runnable Interface - Both readToFile and writeToFile classes implement runnable, threading is demonstrated while reading in the text file at the start of the program
