package com.oops.encapsulation;

/**
 * EncapsulationExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.encapsulation
 * @created Sep 13, 2024
 */
public class EncapsulationExample {

    private String name;

    private int age;

    public EncapsulationExample(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        EncapsulationExample encapsulationExample = new EncapsulationExample("mano", 23);

        System.out.println("=================================");
        System.out.println(encapsulationExample.getName());
        System.out.println(encapsulationExample.getAge());

        encapsulationExample.setAge(25);
        encapsulationExample.setName("Karuna");

        System.out.println("==================================");
        System.out.println(encapsulationExample.getName());
        System.out.println(encapsulationExample.getAge());
    }
}
