class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canMap = new boolean[128][128];
        for (char[] map : mappings) {
            canMap[map[0]][map[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char fromChar = sub.charAt(j);
                char toChar = s.charAt(i + j);
                if (fromChar != toChar && !canMap[fromChar][toChar]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}