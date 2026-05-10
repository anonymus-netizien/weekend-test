package com.java.weekendtest.day09052026.medium;

import java.util.Scanner;

public class ArrayStack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();
        int[] stack = new int[size];
        int top = -1;

        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            stack[++top] = sc.nextInt();
        }

        int choice;
        do {
            System.out.println("\n1.Push  2.Pop  3.Peek  4.Display  5.Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    if (top == stack.length - 1) {
                        System.out.println("Stack Overflow");
                    } else {
                        System.out.print("Push: ");
                        stack[++top] = sc.nextInt();
                        System.out.println(stack[top] + " pushed");
                    }
                    break;

                case 2:
                    if (top == -1) {
                        System.out.println("Stack Underflow");
                    } else {
                        System.out.println("Popped: " + stack[top]);
                        top--;
                    }
                    break;

                case 3:
                    if (top == -1) {
                        System.out.println("Stack empty");
                    } else {
                        System.out.println("Top: " + stack[top]);
                    }
                    break;

                case 4:
                    if (top == -1) {
                        System.out.println("Stack empty");
                    } else {
                        System.out.print("Stack: ");
                        for (int i = top; i >= 0; i--) {
                            System.out.print(stack[i] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 5:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid");
            }
        } while (choice != 5);

        sc.close();
    }
}