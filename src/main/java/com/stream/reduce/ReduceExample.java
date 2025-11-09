package com.stream.reduce;

import com.methodreference.Employee;
import com.methodreference.EmployeeDAO;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * ReduceExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream.reduce
 * @created Mar 11, 2025
 */
public class ReduceExample {

    public static void main(String[] args) {
        List<Integer> integers = Stream.of(5,1,3,2,6,2).collect(Collectors.toList());

        Integer reduce = integers.stream().reduce(0, Integer::sum);
        System.out.println(reduce);

        Optional<Integer> max1 = integers.stream().reduce((a, b) -> a > b ? a : b);
        System.out.println(max1);
        Integer max = integers.stream().reduce(0, Integer::max);
        Optional<Integer> min1 = integers.stream().reduce((a, b) -> a < b ? a : b);
        System.out.println(min1);
        Optional<Integer> min = integers.stream().reduce(Integer::min);
        System.out.println(max);
        System.out.println(min);

        int sum = integers.stream().mapToInt(i -> i).sum();
        System.out.println(sum);

        OptionalDouble average = integers.stream().mapToDouble(Integer::intValue).average();
        System.out.println(average);

        List<String> words = Arrays.asList("hibernate", "corejava", "springboot");

        String s = words.stream().reduce((a, b) -> a.length() > b.length() ? a : b).get();
        System.out.println(s);

        List<Employee> employees = EmployeeDAO.getAllEmployees();

        int m = employees.stream()
                .filter(employee -> employee.getName().startsWith("M"))
                .mapToInt(value -> value.getId()).sum();

        System.out.println(m);

    }
}
