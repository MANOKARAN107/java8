package com.stream.parallelstream;

import com.methodreference.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

/**
 * ParallelStreamExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream.parallelstream
 * @created Mar 11, 2025
 */
public class ParallelStreamExample {

    static List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            employees.add(new Employee("Employee" + i, i));
        }
        return employees;
    }

    public static void main(String[] args) {

        long start = 0;
        long end = 0;

        /*start = System.currentTimeMillis();
        IntStream.range(1, 100).forEach(System.out::print);
        end = System.currentTimeMillis();
        System.out.println("plain stream : " + (end - start));

        start = System.currentTimeMillis();
        IntStream.range(1, 100).parallel().forEach(System.out::print);
        end = System.currentTimeMillis();

        System.out.println("parallel stream : " + (end - start));*/


       /* IntStream.range(1,10).forEach(x -> {
            System.out.println("Thread ::" + Thread.currentThread().getName());
        });

        IntStream.range(1,10).parallel().forEach(x -> {
            System.out.println("Thread :: " + Thread.currentThread().getName());
        });*/

       List<Employee> employees = getEmployees();

        start = System.currentTimeMillis();
        employees.stream().mapToDouble(Employee::getId).average();
        end = System.currentTimeMillis();

        System.out.println("Normal : " + (end - start));

       start = System.currentTimeMillis();
       employees.parallelStream().mapToDouble(Employee::getId).average();
       end = System.currentTimeMillis();

        System.out.println("Parallel : " + (end - start));


    }
}
