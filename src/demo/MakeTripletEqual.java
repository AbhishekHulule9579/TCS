package demo;

import java.util.Arrays;
import java.util.Scanner;

public class MakeTripletEqual {

    public static int minStepsToEqual(int P, int Q, int R) {
        int[] arr = {P, Q, R};
        Arrays.sort(arr); // Sort the array initially

        if (arr[0] == arr[1] && arr[1] == arr[2]) {
            return 0; // Already equal
        }

        int steps = 0;

        while (true) {
            arr[0]++;
            arr[1]++;
            arr[2]--;
            steps++;

            Arrays.sort(arr); // Sort after modification to ensure order

            if (arr[0] == arr[1] && arr[1] == arr[2]) {
                return steps; // All elements are equal
            }

            // Conditions to break the loop if equality isn't achievable
            if ((arr[0] == arr[1] && arr[1] + 1 == arr[2]) || 
                (arr[1] == arr[2] && arr[0] + 1 == arr[1])) {
                return -1; // Cannot make them equal
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) { // Using try-with-resources
            int T = sc.nextInt(); // Number of test cases

            while (T-- > 0) {
                int P = sc.nextInt();
                int Q = sc.nextInt();
                int R = sc.nextInt();
                System.out.println(minStepsToEqual(P, Q, R));
            }
        }
    }
}