class Solution {
    public int candy(int[] r) {

        int left = 0, right = 1;

        int[] count = new int[r.length];

        Arrays.fill(count, 1);

        while (right < r.length) {
            if (r[right] > r[left]) {
                count[right] = count[left] + 1;
            }
            left++;
            right++;
        }

        left = r.length - 2;
        right = r.length - 1;

        while (left >= 0) {
            if (r[left] > r[right]) {
                count[left] = Math.max(count[left], count[right] + 1);
            }
            left--;
            right--;
        }

        int ans = 0;

        for (int i = 0; i < count.length; i++) {
            ans += count[i];
        }

        return ans;

    }
}