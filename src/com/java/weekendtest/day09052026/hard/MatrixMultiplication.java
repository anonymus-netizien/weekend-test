package com.java.weekendtest.day09052026.hard;

import java.util.Scanner;

public class MatrixMultiplication {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Matrix A dimensions
        System.out.print("Enter rows of Matrix A: ");
        int m = sc.nextInt();

        System.out.print("Enter columns of Matrix A: ");
        int n = sc.nextInt();

        // Matrix B dimensions
        System.out.print("Enter rows of Matrix B: ");
        int rowsB = sc.nextInt();

        System.out.print("Enter columns of Matrix B: ");
        int p = sc.nextInt();

        // Validation
        if (n != rowsB) {
            System.out.println("Matrix multiplication not possible");
            return;
        }

        // Matrix declarations
        int[][] A = new int[m][n];
        int[][] B = new int[rowsB][p];
        int[][] C = new int[m][p];

        // Input Matrix A
        System.out.println("Enter elements of Matrix A:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // Input Matrix B
        System.out.println("Enter elements of Matrix B:");
        for (int i = 0; i < rowsB; i++) {
            for (int j = 0; j < p; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        // Matrix multiplication
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        // Print result matrix
        System.out.println("Result Matrix C:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}