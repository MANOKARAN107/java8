package com;

/**
 * Employee.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com
 * @created Jul 13, 2025
 */
public class Employee {
    private String name;
    private String dept;
    private int salary;

    public Employee (String name, String dept, int salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getDept() {
        return this.dept;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return this.salary;
    }

    public String toString() {
        return "Employee { " +
                "name =" + this.name +
                "dept =" + this.dept +
                "salary =" + this.salary +
                "}";
    }
}