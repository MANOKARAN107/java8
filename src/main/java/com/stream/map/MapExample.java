package com.stream.map;

import com.stream.Student;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * MapExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream.map
 * @created Mar 02, 2025
 */
public class MapExample {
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


        List<Integer> ids = studentList.stream().map(Student::getId).collect(Collectors.toList());
        System.out.println(ids);
    }
}
