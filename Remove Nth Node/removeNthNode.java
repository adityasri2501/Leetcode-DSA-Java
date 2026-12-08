class ListNode {
    int val;
    ListNode next;
    public int data;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution_Rn {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head.next == null) {
            return null;
        }
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
        }
        return head;
    }
}
