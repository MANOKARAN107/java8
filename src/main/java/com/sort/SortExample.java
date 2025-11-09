package com.sort;

import com.methodreference.Employee;
import com.methodreference.EmployeeDAO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * SortExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.sort
 * @created Mar 04, 2025
 */
public class SortExample {

    public static void main(String[] args) {

        List<Integer> integers = new ArrayList<>();
        integers.add(2);
        integers.add(4);
        integers.add(1);
        integers.add(8);
        integers.add(6);

        System.out.println(integers);

        Collections.sort(integers);
        Collections.reverse(integers);

        System.out.println(integers);

        integers.stream().sorted().forEach(System.out::print);
        System.out.println();
        integers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::print);
        System.out.println();

        List<Employee> allEmployees = EmployeeDAO.getAllEmployees();

        MyComparator myComparator = new MyComparator();


        System.out.println(allEmployees);

        allEmployees.stream().sorted(myComparator).forEach(System.out::println);

        System.out.println();

        allEmployees.stream().sorted(new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return o2.getId() - o1.getId();
            }
        }).forEach(System.out::println);

        System.out.println();

        allEmployees.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);

        System.out.println();

        allEmployees.stream().sorted(Comparator.comparing(Employee::getName).reversed()).forEach(System.out::println);

    }
}


class MyComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee o1, Employee o2) {
        return o1.getId() - o2.getId();
    }
}