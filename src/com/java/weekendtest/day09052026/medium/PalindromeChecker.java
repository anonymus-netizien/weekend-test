package com.java.weekendtest.day09052026.medium;

import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a phrase: ");
        String phrase = sc.nextLine();
        phrase = phrase.toLowerCase().replaceAll("[^a-z]", "");

        int left = 0, right = phrase.length() - 1;
        while (left < right) {
            if (phrase.charAt(left) != phrase.charAt(right)) {
                System.out.println("It is not a palindrome!");
                return;
            }
            left++;
            right--;
        }

        System.out.println("It is a palindrome!");

        sc.close();
    }
}
