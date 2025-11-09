package com.stream.skipandlimit;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/**
 * SkipAndLimitDemo.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream.skipandlimit
 * @created Mar 15, 2025
 */
public class SkipAndLimitDemo {

    public static void main(String[] args) throws IOException {

        List<Integer> integers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        integers.stream()
                .skip(2)
                .limit(6) // After skip count the positions
                .forEach(System.out::print);

        System.out.println("\n" + "====================================");

        List<String> allLines = Files.readAllLines(Paths.get("data.txt"));

        allLines.stream()
                .skip(1)
                .limit(allLines.size() - 2)
                .forEach(System.out::println);
    }
}
