/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    static ArrayList<Integer> arr = new ArrayList<>();
    
    public static void add(ListNode list){
        if(list == null){
            return;
        }

        arr.add(list.val);
        add(list.next);
    }
    
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        arr.clear();
        ListNode head = null;
        ListNode prev = null;
        add(list1);
        add(list2);
        Collections.sort(arr);
        

        for(int i = 0; i < arr.size(); i++){
            ListNode newN = new ListNode(arr.get(i));

            if(head == null){
                head = newN;
            }else{
                prev.next = newN;
            }

            prev = newN;
        }

        return head;

    }
}