package com.generics.upperbounds;

/**
 * Teacher.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.upperbounds
 * @created Feb 12, 2025
 */
public class Teacher extends SchoolPerson {
    private String subject;

    public Teacher(String name, String subject) {
        super(name);
        this.subject = subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSubject() {
        return this.subject;
    }

    public String toString() {
        return "Teacher = (name = "+this.getName()+", subject = "+ this.subject+")";
    }
}