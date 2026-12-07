class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        StringBuilder sb = new StringBuilder(hamsters);
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (sb.charAt(i) == 'H') {
                // Already fed by a bucket placed to the left
                if (i > 0 && sb.charAt(i - 1) == 'B') {
                    continue;
                }

                // Greedily place a bucket to the right so it can also feed index i + 2
                if (i + 1 < n && sb.charAt(i + 1) == '.') {
                    sb.setCharAt(i + 1, 'B');
                    buckets++;
                } 
                // Otherwise place a bucket to the left if possible
                else if (i > 0 && sb.charAt(i - 1) == '.') {
                    sb.setCharAt(i - 1, 'B');
                    buckets++;
                } 
                // Neither side can hold a bucket
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}