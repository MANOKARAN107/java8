package com.serializable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * Student.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.serializable
 * @created Feb 08, 2025
 */
public class Student implements Serializable {
    private String name;
    private int age;
    private transient boolean celebrity;
    private Department department;
    private static final long serialVersionUID = 1L;

    public Student(String name, int age, boolean celebrity, Department department) {
        this.name = name;
        this.age = age;
        this.celebrity = celebrity;
        this.department = department;
    }

    /* // when department class not implements Serializable interface
    private void writeObject(ObjectOutputStream stream) throws Exception {
        stream.writeObject(this.name);
        stream.writeInt(this.age);
        stream.writeObject(this.department.getName());
    }

    private void readObject(ObjectInputStream stream) throws Exception {
        this.name = (String) stream.readObject();
        this.age = stream.readInt();
        String name = (String) stream.readObject();
        this.department = new Department(name);
    }*/

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean getCelebrity() {
        return celebrity;
    }

    public void setCelebrity(boolean celebrity) {
        this.celebrity = celebrity;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", celebrity=" + celebrity +
                ", department=" + department +
                '}';
    }
}

class Department implements Serializable{
    String name;

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Department{" +
                "name='" + name + '\'' +
                '}';
    }
}