package com.lamda.bipredicate;

import java.util.function.BiPredicate;

/**
 * BiPredicateExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.lamda.bipredicate
 * @created Feb 08, 2025
 */
public class BiPredicateExample implements BiPredicate<String, String> {
    @Override
    public boolean test(String s, String s2) {
        return s.equals(s2);
    }

    public static void main(String[] args) {
        boolean bool = new BiPredicateExample().test("mano", "mano");
        System.out.println(bool);

        BiPredicate<String, String> biPredicate = new BiPredicate<String, String>() {
            @Override
            public boolean test(String s, String s2) {
                return s.equals(s2);
            }
        };

        System.out.println(biPredicate.test("mano", "mano"));

        BiPredicate<String, String> biPredicate1 = (s, s2) -> s.equals(s2);

        System.out.println(biPredicate.test("mano", "mank"));

        System.out.println(biPredicate.or((s, s2)-> s.length() == s2.length()).test("mano", "mank"));
    }
}
