package com;

/**
 * User.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com
 * @created Jul 13, 2025
 */
public class User {
    private int id;
    private String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return "User {" + "id =" + this.id + ", name =" + this.name + "}";
    }
}