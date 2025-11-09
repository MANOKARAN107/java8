package com.sort;

import com.methodreference.Employee;
import com.methodreference.EmployeeDAO;
import com.mysql.cj.jdbc.JdbcConnection;

import java.util.*;

/**
 * MapSortExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.sort
 * @created Mar 05, 2025
 */
public class MapSortExample {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();
        map.put("eight", 8);
        map.put("one", 1);
        map.put("six", 6);
        map.put("four", 4);
        map.put("five", 5);

        ArrayList<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
//        System.out.println(entries);

        /*Collections.sort(entries, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getValue()-o2.getValue();
            }
        });
*/

//        Collections.sort(entries, ((o1, o2) -> o1.getKey().compareTo(o2.getKey())));

//        Collections.sort(entries, (Comparator.comparing(Map.Entry::getValue)));

//        map.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(System.out::println);
//        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);

//        System.out.println(entries);

        Map<Employee, Integer> employeeIntegerMap = new HashMap<>();

        Random random = new Random();
        EmployeeDAO.getAllEmployees().forEach(e -> {
            employeeIntegerMap.put( e, random.nextInt(100));
        });

//        System.out.println(employeeIntegerMap);

        List<Map.Entry<Employee, Integer>> entries1 = new ArrayList<>(employeeIntegerMap.entrySet());

        System.out.println(entries1);

//        Collections.sort(entries1, ((o1, o2) -> o1.getKey().getName().compareTo(o2.getKey().getName())));

//        Collections.sort(entries1, (Comparator.comparing(o -> o.getKey().getName())));

//        employeeIntegerMap.entrySet().stream().sorted(Comparator.comparing(k -> k.getKey().getName()));

//        employeeIntegerMap.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(Employee::getName))).forEach(System.out::println);

//        employeeIntegerMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);

        /*employeeIntegerMap.entrySet().stream().sorted(new Comparator<Map.Entry<Employee, Integer>>() {
            @Override
            public int compare(Map.Entry<Employee, Integer> o1, Map.Entry<Employee, Integer> o2) {
                return o1.getKey().getName().compareTo(o2.getKey().getName());
            }
        }).forEach(System.out::println);*/

//        System.out.println(entries1);
    }
}
