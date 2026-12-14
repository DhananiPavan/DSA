class Solution {
    public int minFallingPathSum(int[][] m) {
        int dp[][] = new int[m.length][m[0].length];
       for (int j = 0; j < m[0].length; j++) {
            dp[0][j] = m[0][j];
        }
        for (int i = 1; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                int up = dp[i - 1][j];

                int leftDiagonal = (j > 0)
                        ? dp[i - 1][j - 1]
                        : Integer.MAX_VALUE;

                int rightDiagonal = (j < m[0].length - 1)
                        ? dp[i - 1][j + 1]
                        : Integer.MAX_VALUE;

                dp[i][j] = m[i][j] + Math.min(
                        up, Math.min(leftDiagonal, rightDiagonal));
            }
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < m.length; i++) {
            ans = Math.min(ans, dp[m.length - 1][i]);
        }
        return ans;

    }
}