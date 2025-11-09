package com.generics.upperbounds;

/**
 * Student.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.upperbounds
 * @created Feb 12, 2025
 */
public class Student extends SchoolPerson {
    private String bestSubject;

    public Student(String name, String bestSubject) {
        super(name);
        this.bestSubject = bestSubject;
    }

    public String getBestSubject() {
        return this.bestSubject;
    }

    public void setSubject(String bestSubject) {
        this.bestSubject = bestSubject;
    }

    public String toString() {
        return "Student = (name = "+this.getName()+", bestSubject = "+ this.bestSubject+")";
    }
}