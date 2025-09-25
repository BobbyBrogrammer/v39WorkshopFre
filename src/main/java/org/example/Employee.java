package org.example;

import java.time.LocalDate;

//-----Subclass ärver från Person
public class Employee extends Person {
    private int employeeId;
    private int salary;
    private static int nextEmployeeId = 0; //Första objektet som skapas ska ha 0

//---------------Konstruktor--------------------------------------------------------------
    public Employee(String name, LocalDate dateOfBirth, int salary) {
        super(name, dateOfBirth);
        nextEmployeeId++;
        this.employeeId = nextEmployeeId;
        this.salary = salary;
        this.secret = 25;
    }
//-----------------Getter&Setter EmployeeId------------------------------------
    public int getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
//-----------------Getter&Setter Salary---------------------------------------
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
//-----------------------------------------------------------
    @Override
    public String introducePerson() {
        return super.introducePerson() + " Salary: " + salary + "kr";
    }

}
