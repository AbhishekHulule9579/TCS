package infosys;

import java.util.Scanner;

public class I5_Spriral_Transverse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the row of the matrix");
        int row = sc.nextInt();

        System.out.println("Enter the column of the matrix");
        int col = sc.nextInt();

        System.out.println("Enter the matrix");
        int[][] mat = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        System.out.println("Spiral Traversal of the matrix is as follows:");
        int top = 0, bottom = row - 1, left = 0, right = col - 1;

        while (left <= right && top <= bottom) {
            // Traverse top row
            for (int i = left; i <= right; i++)
                System.out.print(mat[top][i] + " ");
            top++;

            // Traverse right column
            for (int i = top; i <= bottom; i++)
                System.out.print(mat[i][right] + " ");
            right--;

            // Traverse bottom row
            if (top <= bottom) {
                for (int i = right; i >= left; i--)
                    System.out.print(mat[bottom][i] + " ");
                bottom--;
            }

            // Traverse left column
            if (left <= right) {
                for (int i = bottom; i >= top; i--)
                    System.out.print(mat[i][left] + " ");
                left++; // ✅ fixed (was left--)
            }
        }

        System.out.println();
        sc.close();
    }
}