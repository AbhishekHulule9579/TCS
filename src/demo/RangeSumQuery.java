package demo;

import java.util.*;

public class RangeSumQuery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt(); // Number of queries

        for (int t = 0; t < T; t++) {
            int i = sc.nextInt();
            int j = sc.nextInt();

            if (i < 0 || j >= 10000 || i >= j) {
                System.out.println("invalid input i&j i <= j < 10000");
            } else {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum += k;
                }
                System.out.println(sum);
            }
        }
        sc.close();
    }
}
