class Solution {
    public int longestPalindromeSubseq(String s) {
        char[] c = s.toCharArray();
        int n = c.length;
        int[][] memo = new int[n][n];
        return dfs(c, 0, n - 1, memo);
    }

    private int dfs(char[] c, int i, int j, int[][] memo) {
        if (i > j) return 0;
        if (i == j) return 1;
        if (memo[i][j] != 0) return memo[i][j];

        if (c[i] == c[j]) {
            memo[i][j] = 2 + dfs(c, i + 1, j - 1, memo);
        } else {
            memo[i][j] = Math.max(dfs(c, i + 1, j, memo), dfs(c, i, j - 1, memo));
        }
        return memo[i][j];
    }
}