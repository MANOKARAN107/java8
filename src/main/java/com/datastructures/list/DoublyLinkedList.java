package com.datastructures.list;

import java.util.LinkedList;

/**
 * DoublyLinkedList.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.list
 * @created Sep 26, 2024
 */
public class DoublyLinkedList {

    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();

        linkedList.add("karunakaran");
        linkedList.add("manokaran");
        linkedList.add("manibharathi");
        linkedList.add("dhamodharan");
        linkedList.add("dhanush");

        System.out.println(linkedList);

        linkedList.remove("dhanush");
        System.out.println(linkedList);
        linkedList.remove("manibharathi");

        System.out.println(linkedList);
        linkedList.addFirst("first");
        System.out.println(linkedList);
        linkedList.addLast("last");
        System.out.println(linkedList);
        System.out.println(linkedList.getFirst());
        System.out.println(linkedList.getLast());
        System.out.println(linkedList.get(2));
        linkedList.clear();
        System.out.println(linkedList);
    }
}
