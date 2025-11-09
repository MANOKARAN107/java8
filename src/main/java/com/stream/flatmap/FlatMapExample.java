package com.stream.flatmap;

import com.stream.Student;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * FlatMapExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream.flatmap
 * @created Mar 05, 2025
 */
public class FlatMapExample {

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


        List<String> collect = studentList.stream().map(Student::getDept).collect(Collectors.toList());
        System.out.println(collect);

        List<List<String>> collect1 = studentList.stream().map(Student::getContacts).collect(Collectors.toList());
        System.out.println(collect1);

        List<String> collect2 = studentList.stream().flatMap(s -> s.getContacts().stream()).collect(Collectors.toList());
        System.out.println(collect2);
    }
}
