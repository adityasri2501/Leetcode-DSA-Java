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

    public boolean cal(TreeNode root, int target){
        if(root.left == null && root.right == null){
            if(target - root.val == 0){
                return true;
            } else {
                return false;
            }
        }

        boolean res = false;

        if(root.left != null){
            res |= cal(root.left, target - root.val);
        }

        if(res){
            return true;
        }
        
        if(root.right != null){
            res |= cal(root.right, target - root.val);
        }

        return res;
    }

    public boolean hasPathSum(TreeNode root, int target) {
        boolean ans = false;

        if(root == null){
            return ans;
        } else if(root.left == null && root.right == null){
            if(root.val == target){
                return !ans;
            } else {
                return ans;
            }
        }

        if(root.left != null){
            ans |= cal(root.left, target - root.val);
        }

        if(ans){
            return true;
        }
        
        if(root.right != null){
            ans |= cal(root.right, target - root.val);
        }

        return ans;
    }
}