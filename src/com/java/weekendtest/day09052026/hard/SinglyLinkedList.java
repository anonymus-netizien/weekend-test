package com.java.weekendtest.day09052026.hard;

public class SinglyLinkedList {
    static class Node {
        int node;
        Node next;

        Node(int node) {
            this.node = node;
            this.next = null;
        }
    }

    Node head;

    public void insertAtEnd(int val) {
        Node newNode = new Node(val);

        //if list is empty
        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) { // moves until end, till the next is null
            current = current.next;
        }
        current.next = newNode; //linking new node at last
    }

    public void deleteByValue(int val) {
        if (head == null) { // checks if list is empty
            return;
        }

        if (head.node == val) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.node != val) {
            current = current.next;
        }
        current.next = current.next.next;
    }

    public void reverse() {
        Node previous = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = previous;

            previous = current;
            current = next;
        }
        head = previous;
    }

    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.node + " ");
            current = current.next;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtEnd(3);
        list.insertAtEnd(4);
        list.insertAtEnd(5);
        System.out.println("List after insertion:");
        list.printList();

        list.deleteByValue(3);
        System.out.println("List after deletion:");
        list.printList();

        list.reverse();
        System.out.println("List after reversing:");
        list.printList();


    }
}
