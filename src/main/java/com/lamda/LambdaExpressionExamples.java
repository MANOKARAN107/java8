package com.lamda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * LambaExpressionExamples.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.lamda
 * @created Feb 08, 2025
 */
public class LambdaExpressionExamples {

    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        books.add(new Book("JavaCourse", 1, 20));
        books.add(new Book("WebService", 2, 20));
        books.add(new Book("SpringBoot", 3, 20));
        books.add(new Book("Hibernate", 4, 20));
        books.add(new Book("Javascript", 5, 20));

        System.out.println(books);

        MyFunctionalInterface myFunctionalInterface = new MyFunctionalInterface();

//        Collections.sort(books, ((o1, o2) -> o1.getName().compareTo(o2.getName())));

//        Collections.sort(books, myFunctionalInterface);

        System.out.println(books);
    }
}

class MyFunctionalInterface implements Comparator<Book> {

    @Override
    public int compare(Book o1, Book o2) {
        return o1.getName().compareTo(o2.getName());
    }
}