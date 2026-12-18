class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        long totalCost = prefCost[n];
        long kLong = k;

        for (int j = 1; j <= n; j++) {
            for (int i = 0; i < j; i++) {
                long subCost = prefCost[j] - prefCost[i];
                long suffixCost = totalCost - prefCost[i];
                long candidate = dp[i] + prefNums[j] * subCost + kLong * suffixCost;
                if (candidate < dp[j]) {
                    dp[j] = candidate;
                }
            }
        }

        return dp[n];
    }
}