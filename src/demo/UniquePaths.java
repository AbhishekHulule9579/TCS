package demo;

public class UniquePaths {
    public static int uniquePaths(int m, int n) {
        if (m == 1 || n == 1) {
            return 1;
        }

        m--;
        n--;

        if (m < n) { 
            int temp = m;
            m = n;
            n = temp;
        }

        long result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * (m + i) / i;
        }

        return (int) result;
    }

    public static void main(String[] args) {
        int m1 = 3, n1 = 7;
        System.out.println("Input: " + m1 + " " + n1);
        System.out.println("Output: " + uniquePaths(m1, n1)); // Output: 28

        int m2 = 4, n2 = 3;
        System.out.println("Input: " + m2 + " " + n2);
        System.out.println("Output: " + uniquePaths(m2, n2)); // Output: 10
    }
}