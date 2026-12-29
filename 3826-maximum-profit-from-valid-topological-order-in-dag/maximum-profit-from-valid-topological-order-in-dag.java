


class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int totalMasks = 1 << n;

        int[] prerequisites = new int[n];

        // Build prerequisite bitmasks
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= (1 << u);
        }

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                // Skip nodes already processed
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & prerequisites[v]) != prerequisites[v]) {
                    continue;
                }

                int newMask = mask | (1 << v);

                int newProfit = dp[mask] + score[v] * position;

                dp[newMask] = Math.max(
                    dp[newMask],
                    newProfit
                );
            }
        }

        return dp[totalMasks - 1];
    }
}
