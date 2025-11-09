package com.interview;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Java8InterviewExamples.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.interview
 * @created Mar 16, 2025
 */
public class Java8InterviewExamples {

    public static void occurrenceOnwards() {
        String string = "ilovejavatechie";

        Map<String, Long> collect = Arrays.stream(string.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);
    }

    public static void occurrenceOfDuplicateWord() {
        String string = "ilovejavatechie";

        List<String> collect = Arrays.stream(string.split(""))
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet().stream()
                .filter(stringLongEntry -> stringLongEntry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println(collect);
    }

    public static void uniqueElements() {
        String string = "ilovejavatechie";

        List<String> collect = Arrays.stream(string.split(""))
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet().stream()
                .filter(stringLongEntry -> stringLongEntry.getValue() == 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        System.out.println(collect);
    }

    public static void firstNotRepeatElement() {
        String string = "ilovejavatechie";

        String key = Arrays.stream(string.split(""))
                .collect(Collectors.groupingBy(s -> s, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(stringLongEntry -> stringLongEntry.getValue() == 1)
                .findFirst().get().getKey();
        System.out.println(key);
    }

    public static void secondHighestNumber() {
        int[] integers = {2,1,4,8,21,5,11};

        Integer integer = Arrays.stream(integers).boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        System.out.println(integer);
    }

    public static void largestString() {
        String[] strings = {"java", "springboot", "hibernate", "amazonwebservices"};
        String s = Arrays.stream(strings)
                .reduce((w1, w2) -> w1.length() > w2.length() ? w1 : w2)
                .get();

        System.out.println(s);
    }

    public static void numberStartsWith1() {
        int[] ints = {2,4,1,5,11,6};

        List<String> collect = Arrays.stream(ints).boxed()
                .map(String::valueOf)
                .filter(s -> s.startsWith("1"))
                .collect(Collectors.toList());
        System.out.println(collect);
    }

    public static void joinExample() {
        List<String> nos = Arrays.asList("1", "2", "3", "4");

        String join = String.join(",", nos);
        System.out.println(join);
    }

    public static void skipAndLimitExample() {
        IntStream.rangeClosed(1, 10)
                .boxed()
                .skip(1)
                .limit(8)
                .forEach(System.out::println);
    }

    public static void sortList() {
        List<Integer> integers = Arrays.asList(1, 4, 5, 6, 3, 7);

        List<Integer> sorted = integers.stream().sorted().collect(Collectors.toList());
        System.out.println(sorted);

    }

    public static void sortMap() {
        Map<String, Integer> map = new HashMap<>();
        map.put("mani", 21);
        map.put("mano", 23);
        map.put("karuna", 24);

        map.entrySet().stream()
                .sorted(Comparator.comparingInt(Map.Entry::getValue))
                .forEach(System.out::println);

        System.out.println("======================================");

        map.entrySet().stream()
                .sorted(Map.Entry.comparingByKey((s1,s2)-> s1.compareTo(s2)))
                .forEach(System.out::println);
    }

    public static void flatMapExample() {
        List<List<Integer>> lists = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));

        List<Integer> collect = lists.stream().flatMap(Collection::stream).collect(Collectors.toList());
        System.out.println(collect);
    }

    public static void main(String[] args) {
        /*occurrenceOnwards();
        occurrenceOfDuplicateWord();
        uniqueElements();
        firstNotRepeatElement();
        secondHighestNumber();
        largestString();
        numberStartsWith1();
        joinExample();
        skipAndLimitExample();
        sortList();
        sortMap();
        flatMapExample();*/
    }
}
