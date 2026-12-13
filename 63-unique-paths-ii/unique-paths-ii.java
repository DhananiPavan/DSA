class Solution {
    public int uniquePathsWithObstacles(int[][] o) {
        int m = o.length;
        int n = o[0].length;

        if (o[0][0] == 1) {
            return 0;
        }

        o[0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (o[i][j] == 1 && !(i == 0 && j == 0)) {
                    o[i][j] = -1;
                } else if (!(i == 0 && j == 0)) {
                    int up = 0;
                    int left = 0;

                    if (i > 0 && o[i - 1][j] != -1) {
                        up = o[i - 1][j];
                    }

                    if (j > 0 && o[i][j - 1] != -1) {
                        left = o[i][j - 1];
                    }

                    o[i][j] = up + left;
                }
            }
        }

        return o[m - 1][n - 1] == -1 ? 0 : o[m - 1][n - 1];
    }
}