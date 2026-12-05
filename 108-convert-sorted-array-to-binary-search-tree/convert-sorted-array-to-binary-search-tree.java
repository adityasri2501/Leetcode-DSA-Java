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
    public TreeNode build(int []arr, int left, int right){
        if(left > right){
            return null;
        }
        int mid = Math.floorDiv(left + right, 2);
        TreeNode root = new TreeNode(arr[mid]);
        root.left = build(arr, left, mid - 1);
        root.right = build(arr, mid + 1, right);
        return root;
    }

    public TreeNode sortedArrayToBST(int[] arr) {
        int mid = Math.floorDiv(arr.length, 2);
        TreeNode root = new TreeNode(arr[mid]);
        root.left = build(arr, 0, mid - 1);
        root.right = build(arr, mid + 1, arr.length - 1);
        return root;
    }
}