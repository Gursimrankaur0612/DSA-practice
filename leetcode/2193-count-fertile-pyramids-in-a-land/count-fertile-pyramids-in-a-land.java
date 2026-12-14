class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Upright pyramids: bottom-up (r from m - 1 down to 0)
        int[][] up = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int downLeft = (r + 1 < m && c - 1 >= 0) ? up[r + 1][c - 1] : 0;
                    int downMid  = (r + 1 < m) ? up[r + 1][c] : 0;
                    int downRight = (r + 1 < m && c + 1 < n) ? up[r + 1][c + 1] : 0;

                    up[r][c] = 1 + Math.min(downMid, Math.min(downLeft, downRight));
                    total += up[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids: top-down (r from 0 up to m - 1)
        int[][] down = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    int upLeft = (r - 1 >= 0 && c - 1 >= 0) ? down[r - 1][c - 1] : 0;
                    int upMid  = (r - 1 >= 0) ? down[r - 1][c] : 0;
                    int upRight = (r - 1 >= 0 && c + 1 < n) ? down[r - 1][c + 1] : 0;

                    down[r][c] = 1 + Math.min(upMid, Math.min(upLeft, upRight));
                    total += down[r][c] - 1;
                }
            }
        }

        return total;
    }
}