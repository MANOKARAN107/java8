package com.methodreference;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * EmployeeDAO.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.methodreference
 * @created Feb 18, 2025
 */
public class EmployeeDAO {

    public static List<Employee> getAllEmployees() {
        return Stream.of(
                new Employee("Manokaran", 1),
                new Employee("Muthulakshmi", 2),
                new Employee("Maheswari", 3),
                new Employee("Aadhiran", 5),
                new Employee("Karunakaran", 4)
                ).collect(Collectors.toList());
    }
}
