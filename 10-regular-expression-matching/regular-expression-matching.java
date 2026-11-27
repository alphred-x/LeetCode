class Solution {
    Boolean[][] memo;

    public boolean isMatch(String s, String p) {
        memo = new Boolean[s.length() + 1][p.length() + 1];
        return dp(s, p, 0, 0);
    }

    boolean dp(String s, String p, int i, int j) {
        if (memo[i][j] != null) {
            return memo[i][j];
        }

        boolean ans;
        if (j == p.length()) {
            ans = (i == s.length());
        } else {
            boolean firstMatch = (i < s.length() &&
                    (p.charAt(j) == s.charAt(i) || p.charAt(j) == '.'));

            if (j + 1 < p.length() && p.charAt(j + 1) == '*') {
                ans = dp(s, p, i, j + 2) || (firstMatch && dp(s, p, i + 1, j));
            } else {
                ans = firstMatch && dp(s, p, i + 1, j + 1);
            }
        }

        memo[i][j] = ans;
        return ans;
    }
}