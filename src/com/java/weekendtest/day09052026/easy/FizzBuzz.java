package com.java.weekendtest.day09052026.easy;

public class FizzBuzz {
    static void main(String[] args) {

        int limit = 50;

        for (int i = 1; i <= limit; i++) {
            if (i % 15 == 0) {
                System.out.print ("  FuzzBuzz  ");
            } else if (i % 3 == 0) {
                System.out.print ("  Fizz  ");
            } else if (i % 5 == 0) {
                System.out.print ("  Buzz  ");
            } else {
                System.out.print (" " + i + " ");
            }
        }
    }
}
