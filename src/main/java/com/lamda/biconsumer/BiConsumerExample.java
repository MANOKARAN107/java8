package com.lamda.biconsumer;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/**
 * BiConsumerExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.lamda.biconsumer
 * @created Feb 08, 2025
 */
public class BiConsumerExample implements BiConsumer<String, Integer> {

    @Override
    public void accept(String o, Integer o2) {
        System.out.println("key : " + o + " value: " + o2);
    }

    public static void main(String[] args) {
        BiConsumerExample biConsumerExample = new BiConsumerExample();
        Map<String, Integer> map = new HashMap<>();
        map.put("mano", 23);
        map.put("karuna", 24);
        map.put("mani", 21);

        map.forEach(biConsumerExample);
        biConsumerExample.accept("mano", 23);

        BiConsumer<String, Integer> biConsumer = new BiConsumer<String, Integer>() {
            @Override
            public void accept(String o, Integer o2) {
                System.out.println("Sting : " + o + " int :" + o2);
            }
        };

        biConsumer.accept("karan", 25);

        BiConsumer<String, Integer> biConsumer1 = (key, value) -> {
            System.out.println("key : " + key  + " value : " + value);
        };
        biConsumer1.accept("mano", 23);

    }
}
