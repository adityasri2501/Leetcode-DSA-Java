class Solution {
    public int minimumAverageDifference(int[] nums) {

        if(nums.length < 2){
            return 0;
        }

        int ans = 0;
        long diff = Long.MAX_VALUE, left = 0, right = 0;
        
        for(int i = 0; i < nums.length; i++){
            right += nums[i];
        }

        for(int i = 0; i < nums.length; i++){
            left += nums[i];
            right -= nums[i];

            long pres = (i < nums.length - 1) ? Math.abs((left / (i+1)) - (right / (nums.length - i - 1))) : Math.abs(left / (i+1));

            if(pres < diff){
                ans = i;
                diff = pres;
            }
        }

        return ans;
    }
}