package com.java.weekendtest.day09052026.medium;

import java.util.Scanner;

public class AnagramChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String first = sc.nextLine();
        System.out.print("Enter second word: ");
        String second = sc.nextLine();

        first = first.toLowerCase().replaceAll("[^a-z]", "");
        second = second.toLowerCase().replaceAll("[^a-z]", "");

        if (first.length() != second.length()) {
            System.out.println("The words are not Anagrams");
            return;
        }

        int[] frequencyCount = new int[26];
        //count character frequency of first word
        for (int i = 0; i < first.length(); i++) {
            char ch = first.charAt(i);
            frequencyCount[ch - 'a']++;
        }

        //count character frequency of second word
        for (int i = 0; i < second.length(); i++) {
            char ch = second.charAt(i);
            frequencyCount[ch - 'a']--;
        }

        //check all frequencies become 0
        for (int count : frequencyCount) {
            if (frequencyCount[count] != 0) {
                System.out.println("Not anagrams");
                return;
            }
        }

        System.out.println(first + " and " + second + " are Anagrams");
        sc.close();

    }
}
