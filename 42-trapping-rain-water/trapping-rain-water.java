class Solution {
    public int trap(int[] h) {
        int ans = 0;

        int []pre = new int[h.length];
        int []suff = new int[h.length];
        int max = h[0];
        pre[0] = max;
        for(int i = 1; i< h.length; i++){
            max = Math.max(max, h[i]);
            pre[i] = max;
        }
        
        max = h[h.length - 1];
        suff[h.length - 1] = max;

        for(int i = h.length - 2; i >= 0; i--){
            max = Math.max(max, h[i]);
            suff[i] = max;
        }

        for(int i = 0; i< h.length; i++){
            ans += Math.min(pre[i], suff[i]) - h[i];
        }

        return ans;
    }
}