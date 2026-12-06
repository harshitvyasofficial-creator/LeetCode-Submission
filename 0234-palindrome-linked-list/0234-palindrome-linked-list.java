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
    public static ArrayList<Integer> arr = new ArrayList<>();

    public static void addNum(ListNode temp){
        if(temp == null){
            return;
        }
        arr.add(temp.val);
        addNum(temp.next);
    }

    public boolean isPalindrome(ListNode head) {
        arr.clear();
        addNum(head);
        int l = 0;
        int r = arr.size()-1;

        while(l < r){
            if(arr.get(l) != arr.get(r)){
                return false;
            }
            l++;
            r--;
        }
        
        return true;
    }
}