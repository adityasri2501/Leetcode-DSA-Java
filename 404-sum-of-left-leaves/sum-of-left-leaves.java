/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int cal(TreeNode root, boolean isLeft){
        if(root.left == null && root.right == null){
            if(isLeft){
                return root.val;
            } else {
                return 0;
            }
        }
        int ans = 0;

        if(root.left != null){
            ans += cal(root.left, true);
        }
        
        if(root.right != null){
            ans += cal(root.right, false);
        }

        return ans;
    }

    public int sumOfLeftLeaves(TreeNode root) {
        if(root.left == null && root.right == null){
            return 0;
        }
        int res = 0;
        if(root.left != null){
            res += cal(root.left, true);
        }
        
        if(root.right != null){
            res += cal(root.right, false);
        }
        return res;
    }
}