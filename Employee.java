package application;

public class Employee {
    private String eNum;       // Employee number
    private String name;       // Employee name
    private String tCourse;    // Training course name
    private int exp;           // Years of experience


    // constructor
    public Employee() {
        this.eNum = "";
        this.name = "";
        this.tCourse = "ERROR";
        this.exp = 0;
    }

    //constructor with error checking
    public Employee(String en, String n, String tc, int e) {
       
        this.exp = e;
        this.eNum = en;
        this.tCourse=tc;
        this.name = n;
        
    }

    // Getter methods
    public String getENum() {
        return this.eNum;
    }

    public String getName() {
        return this.name;
    }

    public String getTCourse() {
        return this.tCourse;
        
    }

    public int getExp() {
        return this.exp;
    }

    // Setter methods
    public void setENum(String en) {
        this.eNum = en;
    }

    public void setName(String n) {
        this.name = n;
    }
   
    // Method to display employee details
   

    // Method to compare if two employees are the same using their employee number
    public boolean isSameEmployee(Employee other) {
        return this.eNum.equals(other.getENum());
    }

    // Overriding the toString method
    @Override
    public String toString() {
        return "Employee Details:\n" +
               "Employee Number: " + this.eNum + "\n" +
               "Name: " + this.name + "\n" +
               "Training Course: " + this.tCourse + "\n" +
               "Years of Experience: " + this.exp + "\n";
    }
}
