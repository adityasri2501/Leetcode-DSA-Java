class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        // suffixCost[i] = cost[i] + cost[i+1] + ... + cost[n-1]
        long[] suffixCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        // dp[i] = minimum cost to split subarray suffix starting at index i
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            for (int r = i; r < n; r++) {
                long numTerm = prefNum[r + 1] + (long) k * (r - i + 1); // adjust if using order-based k folding
                // Using the suffix-cost folding formulation:
                // When splitting at r+1, remaining suffix cost is shifted by k * suffixCost[r + 1]
                long subCost = (prefNum[r + 1] + (long) k) * (prefCost[r + 1] - prefCost[i]);
                long extra = k * suffixCost[r + 1];
                long candidate = subCost + extra + dp[r + 1];
                if (candidate < best) {
                    best = candidate;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}