class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length();
        int m = s2.length();

        if (n + m != s3.length()) {
            return false;
        }

        boolean[] dp = new boolean[m + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                if (i == 0 && j == 0) {
                    dp[j] = true;
                } else if (i == 0) {
                    // Only using characters from s2
                    dp[j] = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
                } else if (j == 0) {
                    // Only using characters from s1
                    dp[j] = dp[j] && s1.charAt(i - 1) == s3.charAt(i - 1);
                } else {
                    // Match current char of s3 with either s1[i - 1] or s2[j - 1]
                    boolean matchS1 = dp[j] && s1.charAt(i - 1) == s3.charAt(i + j - 1);
                    boolean matchS2 = dp[j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1);
                    dp[j] = matchS1 || matchS2;
                }
            }
        }

        return dp[m];
    }
}