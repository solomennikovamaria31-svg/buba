package org.example.clases;

public final class SpiralMatrix {

    private SpiralMatrix() {}
    public static int[][] build(int n) {
        int[][] matrix = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1;
        int counter = 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                matrix[top][i] = counter++;
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                matrix[i][right] = counter++;
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    matrix[bottom][i] = counter++;
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    matrix[i][left] = counter++;
                }
                left++;
            }
        }
        return matrix;
    }

    public static String toString(int[][] matrix) {
        int width = 1;
        if (matrix.length > 0) {
            width = String.valueOf((long) matrix.length * matrix.length).length();
        }
        String fmt = "%" + (width + 1) + "d";
        StringBuilder sb = new StringBuilder();
        for (int[] row : matrix) {
            for (int val : row) {
                sb.append(String.format(fmt, val));
            }
            sb.append(System.lineSeparator());
        }
        return sb.toString();
    }

    public static void print(int[][] matrix) {
        System.out.print(toString(matrix));
    }
}