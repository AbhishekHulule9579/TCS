package demo2;

import java.util.Scanner;

public class ProductExceptSelf {
    public static int[] proExceptSelf(int[] arr) {
        int n = arr.length;
        int[] output = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];
        // Left products
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = arr[i - 1] * left[i - 1];
        }
        // Right products
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = arr[i + 1] * right[i + 1];
        }
        // Final output
        for (int i = 0; i < n; i++) {
            output[i] = left[i] * right[i];
        }
        return output;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of array ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array list");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] result = proExceptSelf(arr);
        for (int aa : result) {
            System.out.print(aa + " ");
        }
        System.out.println();
        sc.close();
    }
}
