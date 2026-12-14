class Solution {
    public int minPathSum(int[][] grid) {
        int dp[][] = new int[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if(i==0 && j==0){
                    dp[i][j]=grid[i][j];
                    continue;
                }
                int up = Integer.MAX_VALUE;
                int down = Integer.MAX_VALUE;
                if (i > 0) {
                    up = dp[i-1][j];

                }
                if (j > 0) {
                    down = dp[i][j-1];
                }
                
                dp[i][j]=grid[i][j]+Math.min(up,down);

            }
        }
        return dp[grid.length-1][grid[0].length-1];
    }
}