class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Normal pyramids: apex is topmost cell (r, c), grows downward (r + 1)
        int[][] normalDp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == m - 1 || c == 0 || c == n - 1) {
                        normalDp[r][c] = 1;
                    } else {
                        int minSub = Math.min(
                            normalDp[r + 1][c - 1],
                            Math.min(normalDp[r + 1][c], normalDp[r + 1][c + 1])
                        );
                        normalDp[r][c] = 1 + minSub;
                    }
                    if (normalDp[r][c] > 1) {
                        total += normalDp[r][c] - 1;
                    }
                }
            }
        }

        // 2. Inverse pyramids: apex is bottommost cell (r, c), grows upward (r - 1)
        int[][] invDp = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r == 0 || c == 0 || c == n - 1) {
                        invDp[r][c] = 1;
                    } else {
                        int minSub = Math.min(
                            invDp[r - 1][c - 1],
                            Math.min(invDp[r - 1][c], invDp[r - 1][c + 1])
                        );
                        invDp[r][c] = 1 + minSub;
                    }
                    if (invDp[r][c] > 1) {
                        total += invDp[r][c] - 1;
                    }
                }
            }
        }

        return total;
    }
}