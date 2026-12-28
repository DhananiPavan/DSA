class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n + 1][m + 1];

        // Step 1: Fill LCS tabulation table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // Step 2: Backtrack from (n, m) to build SCS in reverse
        StringBuilder sb = new StringBuilder();
        int i = n, j = m;
        while (i > 0 && j > 0) {
            if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                sb.append(str1.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                sb.append(str1.charAt(i - 1));
                i--;
            } else {
                sb.append(str2.charAt(j - 1));
                j--;
            }
        }

        // Step 3: Append remaining characters
        while (i > 0) {
            sb.append(str1.charAt(--i));
        }
        while (j > 0) {
            sb.append(str2.charAt(--j));
        }

        return sb.reverse().toString();
    }
}




// class Solution {
//     private int[][] memo;

//     public String shortestCommonSupersequence(String str1, String str2) {
//         int n = str1.length();
//         int m = str2.length();
//         memo = new int[n + 1][m + 1];
//         for (int i = 0; i <= n; i++) {
//             java.util.Arrays.fill(memo[i], -1);
//         }

//         // Step 1: Fill memo[i][j] = LCS length of str1[i:] and str2[j:]
//         lcs(str1, str2, 0, 0);

//         // Step 2: Reconstruct SCS top-down from (0, 0)
//         StringBuilder sb = new StringBuilder();
//         int i = 0, j = 0;
//         while (i < n && j < m) {
//             if (str1.charAt(i) == str2.charAt(j)) {
//                 sb.append(str1.charAt(i));
//                 i++;
//                 j++;
//             } else if (memo[i + 1][j] >= memo[i][j + 1]) {
//                 sb.append(str1.charAt(i));
//                 i++;
//             } else {
//                 sb.append(str2.charAt(j));
//                 j++;
//             }
//         }

//         // Step 3: Append remaining characters
//         while (i < n) {
//             sb.append(str1.charAt(i++));
//         }
//         while (j < m) {
//             sb.append(str2.charAt(j++));
//         }

//         return sb.toString();
//     }

//     private int lcs(String s1, String s2, int i, int j) {
//         if (i == s1.length() || j == s2.length()) {
//             return 0;
//         }
//         if (memo[i][j] != -1) {
//             return memo[i][j];
//         }
//         if (s1.charAt(i) == s2.charAt(j)) {
//             memo[i][j] = 1 + lcs(s1, s2, i + 1, j + 1);
//         } else {
//             memo[i][j] = Math.max(lcs(s1, s2, i + 1, j), lcs(s1, s2, i, j + 1));
//         }
//         return memo[i][j];
//     }
// }