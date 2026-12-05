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

    public int minDepth(TreeNode root) {
        if(root == null){
            return 0;
        }

        ArrayDeque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        int ans = 1;
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i = 0; i< size; i++){
                TreeNode pres = queue.poll();
                if(pres.left == null && pres.right == null){
                    return ans;
                }

                if(pres.left != null){
                    queue.offer(pres.left);
                }

                if(pres.right != null){
                    queue.offer(pres.right);
                }
            }
            ans++;
        }
        return ans;
    }
}