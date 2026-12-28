class Solution {
    public int minLights(int[] a) {

        int max = 0;
        int n = a.length;
        for (int i = 0; i < n; i++) {
            if (a[i] >= n) {
                return 0;
            }
            if (a[i] == 0 && max >0) {
                a[i] = -1;
            }

            max = Math.max(0, max - 1);
            if (a[i] >= max) {
                max = a[i];
            }

        }
        max = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (a[i] >= n) {
                return 0;
            }
            if (a[i] == 0 && max > 0) {
                a[i] = -1;
            }

            max = Math.max(0, max - 1);
            if (a[i] >= max) {
                max = a[i];
            }

        }

        //now compute the consecutive zeros
        int count = 0;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] == 0) {
                count++;
            } else {
                ans +=(count+2)/3;
                count = 0;
            }

        }
       ans +=(count+2)/3;
        return ans;

    }
}
