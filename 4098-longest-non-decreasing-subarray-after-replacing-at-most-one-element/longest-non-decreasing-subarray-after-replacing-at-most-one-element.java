class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // pref[i] = length of longest non-decreasing subarray ending at index i
        int[] pref = new int[n];
        pref[0] = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            ans = Math.max(ans, pref[i]);
        }

        // suff[i] = length of longest non-decreasing subarray starting at index i
        int[] suff = new int[n];
        suff[n - 1] = 1;
        ans = Math.max(ans, suff[n - 1]);

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
            ans = Math.max(ans, suff[i]);
        }

        // Consider replacing a single element at index i
        for (int i = 0; i < n; i++) {
            // Option 1: Extend left non-decreasing subarray by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, pref[i - 1] + 1);
            }
            // Option 2: Extend right non-decreasing subarray by replacing nums[i]
            if (i + 1 < n) {
                ans = Math.max(ans, suff[i + 1] + 1);
            }
            // Option 3: Bridge left and right subarrays if nums[i-1] <= nums[i+1]
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return ans;
    }
}