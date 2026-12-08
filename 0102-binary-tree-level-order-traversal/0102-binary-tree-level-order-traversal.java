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

// class Pair{

//     Integer depth;
//     TreeNode node;

//     Pair(int depth, TreeNode node){
//         this.depth = depth;
//         this.node = node;
//     }
// }

// class Solution {
//     public List<List<Integer>> levelOrder(TreeNode root) {
//         List<List<Integer>> list = new ArrayList<>();

//         if(root == null){
//             return list;
//         }

//         ArrayDeque<Pair> qu = new ArrayDeque<>();

//         qu.offer(new Pair(1, root));

//         while(qu.size() > 0){
//             Pair C = qu.poll();

//             if(C.depth > list.size()){
//                 list.add(new ArrayList<>(List.of(C.node.val)));
//             } else {
//                 list.get(list.size()-1).add(C.node.val);
//             }

//             if(C.node.left != null){
//                 qu.offer(new Pair(C.depth+1, C.node.left));
//             }

//             if(C.node.right != null){
//                 qu.offer(new Pair(C.depth+1, C.node.right));
//             }
//         }

//         return list;

//     }
// }

class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();

        if(root == null){
            return list;
        }

        ArrayDeque<TreeNode> qu = new ArrayDeque<>();

        qu.offer(root);

        while(!qu.isEmpty()){
            int size = qu.size();

            list.add(new ArrayList<>());
            for(int j = 0; j < size; j++){
                TreeNode curr = qu.poll();
                list.get(list.size() - 1).add(curr.val);

                if(curr.left != null){
                    qu.offer(curr.left);
                }

                if(curr.right != null){
                    qu.offer(curr.right);
                }
            }

        }

        return list;
    }
}