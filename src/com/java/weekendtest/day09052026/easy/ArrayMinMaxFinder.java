package com.java.weekendtest.day09052026.easy;

import java.util.Scanner;

public class ArrayMinMaxFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int arraySize = sc.nextInt();

        int[] array = new int[arraySize];

        System.out.println("Enter array elements: ");
        for (int num = 0; num < arraySize; num++) {
            array[num] = sc.nextInt();
        }

        int min = array[0];
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }

            if (array[i] < min) {
                min = array[i];
            }
        }

        System.out.println("Minimum number is " + min);
        System.out.println("Maximum number is " + max);
    }
}
