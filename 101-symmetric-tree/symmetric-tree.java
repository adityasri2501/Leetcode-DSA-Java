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

    public boolean check(TreeNode lside, TreeNode rside) {

        if (lside == null && rside == null) {
            return true;
        } else if ((lside != null && rside == null) || (lside == null && rside != null) || lside.val != rside.val) {
            System.out.println("Stopping recursion");
            return false;
        }

        boolean ans = true;

        ans &= check(lside.left, rside.right) && check(lside.right, rside.left);

        return ans;
    }

    public boolean isSymmetric(TreeNode root) {

        if (root.left != null && root.right != null) {
            System.out.println("Calling function");
            return check(root.left, root.right);
        } else if (root.left == null && root.right == null) {
            return true;
        } else {
            return false;
        }
    }
}