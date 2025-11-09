package com.string;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * String Literal
 * Every sequence of characters that enclosed with double quotes is a string.
 * String object in java programming used to initialize the string variables.
 * String literal are constant and automatically creates the instances of the String class.
 * String literal are stored in a specific memory called string pool. If the same literal use multiple times.
 * java reuses the same instance from the pool, instead of creating new objects.
 * String are immutable. Any operation that alters the string will create a new String object.
 * If you want create a string object without storing in the string pool, use new String("").
 * If want to add that string in the string pool use the intern() method.
 *
 */
public class StringLearning {

    public static void checkByStringPool() {
        String str1 = "Java";
        String str2 = "Java";

        // Since both str1 and str2 refer to the same literal, they point to the same object in the String Pool.
        System.out.println("Comparing reference using \"=\"" + (str1 == str2));  // Output: true (compares references)
        str2 = "Java";
        System.out.println("Comparing reference using \"=\"" + (str1 == str2));
        System.out.println("===========================================");

        String name = "Alice";
        name = name + " Johnson";  // Creates a new String object "Alice Johnson", leaving the original "Alice" unchanged

        String str11 = new String("Java");  // Creates a new String object outside of the String Pool
        String str22 = str1.intern();  // Adds the string to the pool if it's not already present

        System.out.println("true due to stored in string pool " + (str1 == str22));  // true
        System.out.println("false due to one is an obj and other one is from string pool " + (str11 == str22));  // false (str1 is a new object, str2 is from the pool)
        System.out.println("true both refer same literal " + (str22 == "Java"));  // true (both refer to the same literal in the pool)

        System.out.println("============================================");

        String s1 = "Java";
        String s2 = "Java";

        System.out.println("true same content " + (s1.equals(s2)));  // true (compares content)
        System.out.println("true refer same literal " + (s1 == s2));  // true (both refer to the same literal in the String Pool)

        System.out.println("============================================");

    }


    public static void main(String[] args) {
//        checkByStringPool();
    }
}
