import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 1) {
                    int r2 = r;
                    int c2 = c;

                    // Expand downwards to find bottom-most row of this rectangle
                    while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                        r2++;
                    }

                    // Expand rightwards to find right-most column of this rectangle
                    while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                        c2++;
                    }

                    // Mark all cells in this rectangular group as visited (0)
                    for (int i = r; i <= r2; i++) {
                        for (int j = c; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }

                    result.add(new int[]{r, c, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}