package com.datastructures.list;

import java.util.HashMap;
import java.util.LinkedHashMap;

/**
 * SinglyLinkedList.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.list
 * @created Sep 26, 2024
 */
public class SinglyLinkedList {

    private static class Node {
        int data;
        Node next;

        private Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void remove(int data) {
        if (head == null) return;

        if (head.data == data) {
            head = head.next;
            return;
        }

        Node current = head;
        Node prev = null;

        while (current != null && current.data != data) {
            prev = current;
            current = current.next;
        }

        if (current == null) return; // Data not found

        prev.next = current.next;
    }

    public static void main(String[] args) {
        SinglyLinkedList singlyLinkedList = new SinglyLinkedList();

        singlyLinkedList.add(0);
        singlyLinkedList.add(1);
        singlyLinkedList.add(2);
        singlyLinkedList.add(3);
        singlyLinkedList.add(4);
        singlyLinkedList.add(5);

        System.out.print("Initial List : ");
        singlyLinkedList.display();

        System.out.println("===========================================");
        singlyLinkedList.remove(5);
        singlyLinkedList.display();
        System.out.println("===========================================");
        singlyLinkedList.remove(3);
        singlyLinkedList.display();


    }


}
