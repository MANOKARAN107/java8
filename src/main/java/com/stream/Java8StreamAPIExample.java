package com.stream;

import com.Employee;
import com.Person;
import com.User;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Java8StreamAPIExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream
 * @created Sep 23, 2024
 */
public class Java8StreamAPIExample {

    public static void main(String[] args) {

        /*List<Student> studentList = Stream.of(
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

        //System.out.println(studentList);

        List<Student> filteredAgeList = studentList.stream()
                .filter(student -> student.getAge() >= 25 & student.getAge() <= 50)
                .collect(Collectors.toList());

        //System.out.println(filteredAgeList);

        List<String> departments = studentList.stream()
                .map(Student::getDept)
                .distinct()
                .collect(Collectors.toList());

        //System.out.println(departments);

        Set<String> departmentsSet = studentList.stream()
                .map(Student::getDept)
                .collect(Collectors.toSet());

        //System.out.println(departmentsSet);

        List<String> contacts = studentList.stream()
                .flatMap(student -> student.getContacts().stream())
                .distinct()
                .collect(Collectors.toList());

        //System.out.println(contacts);

        Map<String, List<Student>> deptWiseStudents = studentList.stream()
                .collect(Collectors.groupingBy(Student::getDept));

        //System.out.println(deptWiseStudents);

        Map<String, Long> departmentCount = studentList.stream()
                .collect(Collectors.groupingBy(Student::getDept, Collectors.counting()));

        //System.out.println(departmentCount);

        Map.Entry<String, Long> mostDeptCountMap = studentList.stream()
                .collect(Collectors.groupingBy(Student::getDept, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue()).get();

        //System.out.println(mostDeptCountMap);


        List<String> names = studentList.stream().map(Student::getFirstName)
                .sorted()
                .collect(Collectors.toList());

        //System.out.println(names);

        List<Student> sortedStudents = studentList.stream().filter(student -> student.getAge() >= 25)
                .sorted(Comparator.comparing(Student::getFirstName, Comparator.reverseOrder()))
                .collect(Collectors.toList());

        //System.out.println(sortedStudents);

        Map<String, Double> averageAge = studentList.stream()
                .collect(Collectors
                        .groupingBy(Student::getDept,
                                Collectors.averagingInt(Student::getAge)));

        //System.out.println(averageAge);

        Map<String, Optional<Student>> rankedObject = studentList.stream()
                .collect(Collectors
                        .groupingBy(Student::getDept,
                                Collectors.minBy(Comparator.comparing(Student::getRank))));

        //System.out.println(rankedObject);

        Student first = studentList.stream()
                .sorted(Comparator.comparing(Student::getRank))
                .skip(2)
                .findFirst().get();

        //System.out.println(first);*/


        /*List<String> words = Arrays.asList("java", "stream", "filter", "code", "lambda");
        words.stream().filter(word -> word.length() > 4).forEach(System.out::println);*/

        /*List<String> names = Arrays.asList("alice", "bob", "carol");
        String collect = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.joining(","));
        System.out.println(collect);*/

        /*List<Integer> numbers = Arrays.asList(2, 3, 4);
        int sum = numbers.stream()
                .mapToInt(n -> n * n)
                .sum();
        System.out.println(sum);*/

        /*List<Integer> nums = Arrays.asList(5, 3, 8, 1);
        List<Integer> collect = nums.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(collect);*/

        /*List<String> cities = Arrays.asList("London", "Berlin", "Tokyo");
        cities.stream().findFirst().ifPresent(System.out::println);*/

        /*List<String> list = Arrays.asList("apple", "banana", "avocado", "grapes");
        long a = list.stream().filter(word -> word.startsWith("a")).count();
        System.out.println(a);*/

        /*List<Integer> numbers = Arrays.asList(2, 4, 4, 6, 8, 2);
        List<Integer> collect = numbers.stream()
                .filter(n -> n % 2 == 0)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(collect);*/

        /*List<Integer> nums = Arrays.asList(1, 2, 3, 4);
        List<Integer> collect = nums.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println(collect);*/

        /*List<String> animals = Arrays.asList("dog", "cat", "lion", "tiger", "rat");
        Map<Integer, List<String>> collect = animals.stream()
                .collect(Collectors.groupingBy(String::length, Collectors.toList()));
        System.out.println(collect);*/

        /*List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60);
        list.stream()
                .skip(2)
                .limit(3)
                .forEach(System.out::println);*/

        /*List<String> words = Arrays.asList("apple", "banana", "cherry");
        Map<String, Integer> collect = words.stream()
                .collect(Collectors.toMap(s -> s, String::length));
        System.out.println(collect);*/

       /* List<Integer> list = Arrays.asList(3, 6, 2, 9, 5);
        list.stream()
                .reduce(Math::max)
                .ifPresent(System.out::println);*/

        /*List<List<String>> nested = Arrays.asList(
                Arrays.asList("a", "b"),
                Arrays.asList("c", "d")
        );
        List<String> collect = nested.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println(collect);*/

        /*List<Employee> employees = Arrays.asList(
                new Employee("A", "HR", 3000),
                new Employee("B", "IT", 5000),
                new Employee("C", "HR", 4000),
                new Employee("D", "IT", 6000)
        );

        Map<String, Long> collect = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
        System.out.println(collect);

        Map<String, Integer> collect1 = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDept,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(Employee::getSalary)),
                                emp -> emp.map(Employee::getSalary).orElse(0))));
        System.out.println(collect1);*/

        /*List<String> list = Arrays.asList("apple", "banana", "cherry");
        List<String> collect = list.stream()
                .collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList));
        System.out.println(collect);*/

        /*List<List<String>> nested = Arrays.asList(
                Arrays.asList("java", "stream"),
                Arrays.asList("optional", "lambda")
        );
        List<String> o = nested.stream()
                .flatMap(List::stream)
                .filter(s -> s.startsWith("o"))
                .collect(Collectors.toList());
        System.out.println(o);*/

       /* String sentence = "Java 8 introduced streams and lambda expressions";
        Arrays.stream(sentence.split(" "))
                .max(Comparator.comparingInt(String::length))
                .ifPresent(System.out::println);*/

        /*List<String> list = Arrays.asList("hi", "hello", "world");
        IntSummaryStatistics collect = list.stream()
                .collect(Collectors.summarizingInt(String::length));
        System.out.println(collect);*/

        /*List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        Map<Boolean, List<Integer>> collect = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(collect);*/

        /*Optional<String> name = Optional.of("StreamQuiz");
        name.map(String::toUpperCase).ifPresent(System.out::println);*/

        /*Map<String, List<String>> input = new HashMap();
        input.put("a", Arrays.asList("apple", "apricot"));
        input.put("b", Arrays.asList("banana"));

        List<String> collect = input.values().stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(collect);*/

        /*List<User> users = Arrays.asList(
                new User(1, "A"),
                new User(2, "B"),
                new User(1, "C") // duplicate ID
        );
        Map<Integer, User> collect = users.stream()
                .collect(Collectors.toMap(User::getId, u -> u, (u1, u2) -> u1, LinkedHashMap::new));
        System.out.println(collect.values());*/

        /*List<String> words = Arrays.asList("alpha", "beta", "gamma");
        String collect = words.stream()
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println(collect);*/

        /*List<String> csv = Arrays.asList("John,25", "Alice,30", "Bob,28");
        List<Person> collect = csv.stream()
                .map(s -> s.split(",")).map(arr -> new Person(arr[0], Integer.parseInt(arr[1]))).collect(Collectors.toList());
        System.out.println(collect);*/

        /*String input = "banana";
        Map<Character, Long> collect = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(collect);*/

        /*List<String> words = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
        String key = words.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue()).get().getKey();
        System.out.println(key);*/

        /*List<String> list = Arrays.asList("a", "ab", "abc", "ab"); // duplicate "ab"
        Map<String, Integer> collect = list.stream()
                .collect(Collectors.toMap(s -> s, String::length, (w1, w2) -> w1));
        System.out.println(collect);*/


    }
}
