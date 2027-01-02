class Solution {
    public List<List<Integer>> fourSum(int[] arr, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(arr);
        int n = arr.length;
        long targetLong = target;

        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && arr[i] == arr[i - 1]) continue;
            long find = targetLong - arr[i];

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && arr[j] == arr[j - 1]) continue;
                long get = find - arr[j];
                int left = j + 1, right = n - 1;

                while (left < right) {
                    long sum = (long) arr[left] + arr[right];
                    if (sum == get) {
                        res.add(Arrays.asList(arr[i], arr[j], arr[left], arr[right]));
                        left++;
                        right--;
                        while (left < right && arr[left] == arr[left - 1]) {
                            left++;
                        }
                        while (left < right && arr[right] == arr[right + 1]) {
                            right--;
                        }
                    } else if (sum < get) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return res;
    }
}