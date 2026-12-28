class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int coverage = 0;
        int gapLength = 0;
        int additionalBulbs = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            if (coverage == 0) {
                gapLength++;
            } else if (gapLength > 0) {
                additionalBulbs += (gapLength + 2) / 3;
                gapLength = 0;
            }
        }

        if (gapLength > 0) {
            additionalBulbs += (gapLength + 2) / 3;
        }

        return additionalBulbs;
    }
}