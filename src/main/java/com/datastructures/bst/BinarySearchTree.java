package com.datastructures.bst;

/**
 * BinarySearchTree.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.bst
 * @created Oct 22, 2024
 */
class Node {
    int data;
    Node left, right;

    public Node(int item) {
        data = item;
        left = right = null;
    }
}

class BinarySearchTree {
    Node root;

    // Constructor
    BinarySearchTree() {
        root = null;
    }

    // Insert a new node
    void insert(int data) {
        root = insertRec(root, data);
    }

    // Recursive function to insert a new node
    Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    // Inorder traversal of the tree
    void inorder() {
        inorderRec(root);
    }

    // Recursive function for inorder traversal
    void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

    // Search for a node
    boolean search(int key) {
        return searchRec(root, key) != null;
    }

    // Recursive function to search for a node
    Node searchRec(Node root, int key) {
        if (root == null || root.data == key)
            return root;
        if (key < root.data)
            return searchRec(root.left, key);
        return searchRec(root.right, key);
    }

    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();

        /* Insert values into the BST */
        tree.insert(50);
        tree.insert(30);
        tree.insert(20);
        tree.insert(40);
        tree.insert(70);
        tree.insert(60);
        tree.insert(80);

        // Print the inorder traversal (sorted order)
        tree.inorder(); // Output: 20 30 40 50 60 70 80

        // Search for a value
        System.out.println("\nIs 40 present? " + tree.search(40));  // Output: true
        System.out.println("Is 90 present? " + tree.search(90));    // Output: false
    }
}

