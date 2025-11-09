package com.optional;

import com.methodreference.Employee;
import com.methodreference.EmployeeDAO;

import java.util.Optional;

/**
 * OptionalDemo.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.optional
 * @created Mar 06, 2025
 */
public class OptionalDemo {

    static Employee getEmployee(String name) {
        return EmployeeDAO.getAllEmployees().stream().filter(e -> e.equals(name))
                .findAny()
//                .get();
//                .orElseThrow(()-> new IllegalArgumentException("no name present"));
                .orElse(new Employee("mano", 1));

    }

    public static void main(String[] args) throws Throwable {

        Employee student = new Employee(null, 2);

//        Optional optional = Optional.empty(); // give empty optional object
//        System.out.println(optional);

//        Optional studentOptional1 = Optional.of(student.getName()); // when null throws exception
//        System.out.println(studentOptional1);

//        Optional studentOptional2 = Optional.ofNullable(student.getName()); // when null gives empty object else give the value
//        System.out.println(studentOptional2);

//        Optional studentOptional3 = Optional.ofNullable(student.getName());
//        studentOptional3.get(); // throws no such element exception

//        if (studentOptional3.isPresent())
//            System.out.println(studentOptional3.get());

        Optional<String> studentOptional4 = Optional.ofNullable(student.getName());

//        System.out.println(studentOptional4.orElse("mano"));// to get default value

//        System.out.println(studentOptional4.orElseThrow(()-> new IllegalArgumentException("name null")));
// to throw custom exception

//        System.out.println(studentOptional4.map(String::toUpperCase).orElseGet(()-> "mano"));

        System.out.println(getEmployee("mano"));
    }
}
