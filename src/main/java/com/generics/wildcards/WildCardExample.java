package com.generics.wildcards;

import com.generics.upperbounds.Bus;
import com.generics.upperbounds.SchoolPerson;
import com.generics.upperbounds.Student;

/**
 * WildCardExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.wildcards
 * @created Feb 17, 2025
 */
public class WildCardExample {

    public static void transferData(Bus<? extends Student> src, Bus<? super SchoolPerson> dsc) {
        System.out.print("dsc bus rider before switch: ");
        dsc.printRider();
        Student studentInSrcBus = src.getRider();
        System.out.print("dsc bus rider after switch: ");
        dsc.setRider(studentInSrcBus);
        dsc.printRider();
    }
    public static void main(String[] args) {
        Bus<Student> studentBus = new Bus<>(new Student("Mike", "Math"));
        Bus<SchoolPerson> personBus = new Bus<>(new SchoolPerson("Jerry"));

        transferData(studentBus, personBus);
    }
}
