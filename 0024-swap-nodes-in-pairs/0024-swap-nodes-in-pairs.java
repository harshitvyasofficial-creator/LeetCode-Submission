
class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode temp = head;

        if(head == null) return null;
        if(head.next == null) return head;

        ListNode ans = head.next;
        ListNode prev = null;

        while(temp != null && temp.next != null){
            ListNode t = temp;
            temp = temp.next;

            t.next = temp.next;
            temp.next = t;

            if(prev != null){
                prev.next = temp;
            }

            prev = t;
            temp = t.next;
        }

        return ans;
    }
}
