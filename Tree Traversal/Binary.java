class ListNode {
    int val;
    ListNode left;
    ListNode right;

    ListNode(int val) {
        this.val = val;
    }
}

public class Binary {
    public static void main(String[] args) {

        // ---------Left----------------
        
        ListNode root = new ListNode(4);
        root.left = new ListNode(7);
        root.right = new ListNode(3);
        root.left.left = null;
        root.left.right = new ListNode(5);
        root.left.right.left = null;
        root.left.right.right = new ListNode(6);

        // ---------Right--------------

        root.right = new ListNode(3);
        root.right.left = new ListNode(8);
        root.right.right = null;
        root.right.left.left = null;
        root.right.left.right = new ListNode(2);
        root.right.left.right.left = null;
        root.right.left.right.right = new ListNode(1);

        System.out.println(root);

        // while(root != null){
        //     System.out.println(root.val);
        //     if(root.left == null){
        //         root = root.right;
        //     } else {
        //         root = root.left;
        //     }
        // }

        // while (root.left) {
            
        // }

        

    }
}