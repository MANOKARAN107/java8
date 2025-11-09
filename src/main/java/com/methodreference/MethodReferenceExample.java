package com.methodreference;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * MethodReferenceExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.methodreference
 * @created Feb 18, 2025
 */
public class MethodReferenceExample {

    public static void main(String[] args) {
        List<Employee> employees = EmployeeDAO.getAllEmployees();

        Comparable<Employee> comparable = new Comparable<Employee>() {
            @Override
            public int compareTo(Employee o) {
                return o.getId();
            }
        };

        System.out.println(EmployeeDAO.getAllEmployees().stream().map(Employee::getName).collect(Collectors.toList()));
        System.out.println(EmployeeDAO.getAllEmployees().stream().map(Employee::getId).collect(Collectors.toList()));

    }
}
