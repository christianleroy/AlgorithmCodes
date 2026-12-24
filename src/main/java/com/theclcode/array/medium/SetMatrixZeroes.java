package com.theclcode.array.medium;

import java.util.Arrays;

// https://leetcode.com/problems/set-matrix-zeroes/description/
public class SetMatrixZeroes {

    static void main() {
        int[][] matrix = new int[][]{{1, 1, 0}, {1, 1, 0}, {1, 1, 1}};
        setZeroes(matrix);
    }

    public static void setZeroes(int[][] matrix) {

        printMatrix(matrix);
        boolean firstRowZero = false;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    if (i > 0) {
                        matrix[i][0] = 0;
                    } else {
                        firstRowZero = true;
                    }
                    matrix[0][j] = 0;
                }
            }
        }

        for (int r = 1; r < matrix.length; r++) {
            for (int c = 1; c < matrix[0].length; c++) {
                if (matrix[0][c] == 0 || matrix[r][0] == 0) {
                    matrix[r][c] = 0;
                }
            }
        }

        if (matrix[0][0] == 0) {
            for (int r = 0; r < matrix.length; r++) {
                matrix[r][0] = 0;
            }
        }

        if (firstRowZero) {
            Arrays.fill(matrix[0], 0);
        }

        printMatrix(matrix);
    }

    public static void printMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println();

    }

}
