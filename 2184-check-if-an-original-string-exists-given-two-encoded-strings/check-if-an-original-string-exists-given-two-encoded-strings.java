class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n1, n2;
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.memo = new Boolean[n1 + 1][n2 + 1][OFFSET * 2 + 1];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        Boolean cached = memo[i][j][diff + OFFSET];
        if (cached != null) {
            return cached;
        }

        boolean ans = false;

        // 1. Consume a run of digits from s1 (adds positive wildcard length)
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Consume a run of digits from s2 (adds negative wildcard length)
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. Both are at letters (or one ended while the other has pending diff)
        else {
            if (diff == 0) {
                if (i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                    ans = dfs(i + 1, j + 1, 0);
                }
            } else if (diff > 0) {
                // s1 still has `diff` unmatched chars ahead; consume one letter from s2
                if (j < n2) {
                    ans = dfs(i, j + 1, diff - 1);
                }
            } else {
                // s2 still has `-diff` unmatched chars ahead; consume one letter from s1
                if (i < n1) {
                    ans = dfs(i + 1, j, diff + 1);
                }
            }
        }

        memo[i][j][diff + OFFSET] = ans;
        return ans;
    }
}