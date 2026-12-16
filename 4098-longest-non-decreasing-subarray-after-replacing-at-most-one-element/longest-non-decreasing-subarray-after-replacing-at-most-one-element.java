class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // pref[i]: index i par khatam hone wale non-decreasing subarray ki max length
        int[] pref = new int[n];
        pref[0] = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                pref[i] = pref[i - 1] + 1;
            } else {
                pref[i] = 1;
            }
            ans = Math.max(ans, pref[i]);
        }

        // suff[i]: index i se shuru hone wale non-decreasing subarray ki max length
        int[] suff = new int[n];
        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                suff[i] = suff[i + 1] + 1;
            } else {
                suff[i] = 1;
            }
        }

        // Har index i ko replace karke 3 cases check karo
        for (int i = 0; i < n; i++) {
            // Case 1: Sirf left run ko extend karo (nums[i] = nums[i - 1])
            if (i > 0) {
                ans = Math.max(ans, pref[i - 1] + 1);
            }
            // Case 2: Sirf right run ko extend karo (nums[i] = nums[i + 1])
            if (i + 1 < n) {
                ans = Math.max(ans, suff[i + 1] + 1);
            }
            // Case 3: Left aur right dono ko bridge karo agar valid range hai
            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, pref[i - 1] + 1 + suff[i + 1]);
            }
        }

        return ans;
    }
}