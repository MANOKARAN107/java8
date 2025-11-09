package com.datastructures.list;

/**
 * CircularLinkedList.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.list
 * @created Sep 26, 2024
 */
class CircularLinkedList {
    // Node class
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head = null;
    private Node tail = null;

    // Method to add a node to the circular linked list
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {  // If the list is empty
            head = newNode;
            tail = newNode;
            tail.next = head;  // Points back to head to form the circular structure
        } else {
            tail.next = newNode;  // Last node points to the new node
            tail = newNode;       // Tail is now the new node
            tail.next = head;     // New tail points to the head, maintaining the circular structure
        }
    }

    // Method to display the circular linked list
    public void display() {
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }

        Node current = head;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);  // Stop when we reach the starting node again
        System.out.println("(head)");
    }

    // Method to remove a node by value
    public void remove(int value) {
        if (head == null) return;  // Empty list

        Node current = head;
        Node prev = null;

        // If the head needs to be removed
        if (head.data == value) {
            if (head == tail) {  // Only one node in the list
                head = null;
                tail = null;
            } else {
                tail.next = head.next;  // Tail should point to the new head
                head = head.next;
            }
            return;
        }

        // Traverse the list to find the node to be removed
        do {
            prev = current;
            current = current.next;
        } while (current != head && current.data != value);

        if (current == head) {
            // Node not found
            return;
        }

        prev.next = current.next;  // Bypass the node to be removed
        if (current == tail) {     // If we're removing the tail
            tail = prev;           // Update tail
        }
    }

    public static void main(String[] args) {
        CircularLinkedList cll = new CircularLinkedList();

        // Adding nodes
        cll.add(1);
        cll.add(2);
        cll.add(3);
        cll.add(4);

        System.out.println("Circular Linked List:");
        cll.display();  // Output: 1 -> 2 -> 3 -> 4 -> (head)

        // Removing a node
        cll.remove(3);
        System.out.println("After Removing 3:");
        cll.display();  // Output: 1 -> 2 -> 4 -> (head)
    }
}
