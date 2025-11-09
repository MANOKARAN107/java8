package com.stream.filter;

import com.stream.Student;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * FilterExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream.filter
 * @created Mar 02, 2025
 */
public class FilterExample {
    public static void main(String[] args) {

        List<Student> studentList = Stream.of(
                new Student(1, "Manokaran", "Ezhumalai", 3, "Computer Engineering",
                        Arrays.asList("6383186269", "8485485727"), 23),
                new Student(2, "Muthulakshmi", "Murugan", 1, "Information Technology",
                        Arrays.asList("8578373884", "334793874983"), 30),
                new Student(3, "Maheswari", "Prakash", 2, "Computer Engineering",
                        Arrays.asList("8578373884", "334793874983"), 30),
                new Student(4, "Karunakaran", "Ezhumalai", 4, "Commerce",
                        Arrays.asList("8578373884", "334793874983"), 25),
                new Student(5, "Manibharathi", "Ezhumalai", 5, "Information Technology",
                        Arrays.asList("8578373884", "334793874983"), 21))
                .collect(Collectors.toList());

        List<Student> collect = studentList.stream().filter(s -> s.getId() > 3).collect(Collectors.toList());
//        System.out.println(collect);



        String s = "aabcc";
//        System.out.println(some(s));

    }

    private static String some(String s) {
        StringBuilder result = new StringBuilder();
        int count = 0;
        char tmp = 0;

        for (int i = 0; i < s.length(); i++) {
            char cc = s.charAt(i);

            if (tmp != 0) {
                if (tmp != cc) {
                    result.append(tmp);
                    result.append(count);
                    count = 0;
                }
            }

            if (i+1 >= s.length()) {
                result.append(cc);
                result.append(count+1);
            }
            tmp = cc;
            count++;
        }

        return result.toString();
    }
}
