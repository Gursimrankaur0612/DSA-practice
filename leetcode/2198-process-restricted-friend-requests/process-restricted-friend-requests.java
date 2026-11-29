class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int rootU = dsu.find(requests[i][0]);
            int rootV = dsu.find(requests[i][1]);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean canBeFriends = true;
            // Check if merging rootU and rootV violates any restriction
            for (int[] res : restrictions) {
                int resRootU = dsu.find(res[0]);
                int resRootV = dsu.find(res[1]);

                if ((rootU == resRootU && rootV == resRootV) || 
                    (rootU == resRootV && rootV == resRootU)) {
                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                dsu.union(rootU, rootV);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private static class DSU {
        int[] parent;

        DSU(int n) {
            parent = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX != rootY) {
                parent[rootX] = rootY;
            }
        }
    }
}
