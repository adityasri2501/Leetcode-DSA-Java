import java.util.HashMap;

class Solution {
    public int majorityElement(int[] nums) {
        int element = nums[0], count = 0;
        for(int i : nums){
            if(i == element || count == 0){
                element = i;
                count ++;
            } else{
                count --;
            }
        }
        return element;
    }
}