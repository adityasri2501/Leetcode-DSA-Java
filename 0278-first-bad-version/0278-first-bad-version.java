/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long low = 0, high = n, ans = n;
        while(low <= high){
            long mid = Math.floorDiv(low+high, 2);
            if(isBadVersion((int) mid)){
                ans = mid;
                high = mid - 1;
            } else {
                low = mid+1;
            }
        }
        return (int) ans;
    }
}