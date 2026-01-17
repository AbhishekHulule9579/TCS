package demo;

public class MaxBreadScore {
    public static double maxScore(int[] nums, int k) {
        int n = nums.length;
        double[][] dp = new double[k + 1][n + 1];

        // Iterate through groups
        for (int group = 1; group <= k; group++) {
            for (int i = group; i <= n; i++) {
                double currentSum = 0;
                for (int j = i; j >= group; j--) {
                    currentSum += nums[j - 1];
                    double average = currentSum / (i - j + 1);
                    dp[group][i] = Math.max(dp[group][i], dp[group - 1][j - 1] + average);
                }
            }
        }
        return dp[k][n];
    }

    public static void main(String[] args) {
        // Test Case 1
        int[] nums1 = {9, 1, 2, 3, 9};
        int k1 = 3;
        System.out.println("Max Score for Test Case 1: " + (int) Math.ceil(maxScore(nums1, k1))); // Expected output: 20

        // Test Case 2
        int[] nums2 = {1, 2, 3, 4, 5, 6, 7};
        int k2 = 4;
        System.out.println("Max Score for Test Case 2: " + (int) Math.ceil(maxScore(nums2, k2))); // Expected output: 20
    }
}