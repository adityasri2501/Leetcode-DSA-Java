class Solution {
    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        public UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }

        public int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        public boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
            return true;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int uRoot = uf.find(requests[i][0]);
            int vRoot = uf.find(requests[i][1]);

            // Agar dono pehle se same component mein hain, toh request direct successful hai
            if (uRoot == vRoot) {
                ans[i] = true;
                continue;
            }

            boolean canMerge = true;
            for (int[] res : restrictions) {
                int xRoot = uf.find(res[0]);
                int yRoot = uf.find(res[1]);

                // Check karo ki uRoot aur vRoot ko jodne se xRoot aur yRoot toh nahi jud jayenge
                if ((xRoot == uRoot && yRoot == vRoot) || (xRoot == vRoot && yRoot == uRoot)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                uf.union(uRoot, vRoot);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}