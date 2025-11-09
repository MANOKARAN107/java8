package com.lamda.bifunction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * BiFunctionalExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.lamda.bifunction
 * @created Feb 08, 2025
 */
public class BiFunctionalExample implements BiFunction<List<Integer>, List<Integer>, List<Integer>> {
    @Override
    public List<Integer> apply(List<Integer> integerList, List<Integer> integerList2) {
        return Stream.of(integerList, integerList2)
                .flatMap(List::stream)
                .distinct()
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> list1 = Stream.of(1, 4, 11, 21, 10, 19).collect(Collectors.toList());
        List<Integer> list2 = Stream.of(1, 2, 43, 19, 28).collect(Collectors.toList());

        List<Integer> integers = new BiFunctionalExample().apply(list1, list2);

        System.out.println(integers);

        BiFunction<List<Integer>, List<Integer>, List<Integer>> biFunction = new BiFunction<List<Integer>, List<Integer>, List<Integer>>() {

            @Override
            public List<Integer> apply(List<Integer> integers, List<Integer> integers2) {
                return Stream.of(integers, integers2)
                        .flatMap(List::stream)
                        .distinct()
                        .collect(Collectors.toList());
            }
        };

        List<Integer> anonymouslist = biFunction.apply(list1, list2);

        System.out.println(anonymouslist);

        BiFunction<List<Integer>, List<Integer>, List<Integer>> biFunction1 = (l1, l2) -> Stream.of(l1, l2)
                .flatMap(List::stream)
                .distinct()
                .collect(Collectors.toList());

        System.out.println(biFunction1.andThen((lists)-> lists.stream().sorted().collect(Collectors.toList())).apply(list1, list2));


        Map<String, Integer> map = new HashMap<>();
        map.put("mano", 1000);
        map.put("karuna", 2000);
        map.put("mani", 3000);

        map.replaceAll((key, value)-> value+1000);

        System.out.println(map);

    }
}
