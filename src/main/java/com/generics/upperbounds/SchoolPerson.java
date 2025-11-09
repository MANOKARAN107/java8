package com.generics.upperbounds;

/**
 * SchoolPerson.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.upperbounds
 * @created Feb 12, 2025
 */
public class SchoolPerson {
    private String name;

    public SchoolPerson(String name) {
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
        return "SchoolPerson{" +
                "name='" + name + '\'' +
                '}';
    }
}
