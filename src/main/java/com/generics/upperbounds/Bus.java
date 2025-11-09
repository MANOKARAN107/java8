package com.generics.upperbounds;

/**
 * Bus.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.upperbounds
 * @created Feb 12, 2025
 */
public class Bus<T extends SchoolPerson> {
    private T rider;

    public Bus(T rider) {
        this.rider = rider;
    }

    public T getRider() {
        return rider;
    }

    public void setRider(T rider) {
        this.rider = rider;
    }

    public void printRider() {
        System.out.println(rider.toString());
    }

    public static void main(String[] args) {

        SchoolPerson schoolPerson = new SchoolPerson("Mano");

        Bus bus = new Bus<>(schoolPerson);

        bus.printRider();

        SchoolPerson schoolPerson1 = new Student("Karan", "Maths");
        Bus bus1 = new Bus<>(schoolPerson1);
        bus1.printRider();
    }

}
