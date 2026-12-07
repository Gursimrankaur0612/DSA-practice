class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Option 1: Place bucket to the right (can also feed i + 2)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Bucket at i + 1 covers i and potentially i + 2
                }
                // Option 2: Place bucket to the left
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                }
                // Neither side has an empty spot
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}