import java.util.Arrays;

class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        // There is only 1 way to reach any cell in the first row (always move right)
        Arrays.fill(dp, 1);
        // Start from the second row
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // Current cell = paths from above (dp[j]) + paths from left (dp[j - 1])
                dp[j] += dp[j - 1];
            }
        }

        return dp[n - 1];
    }
}