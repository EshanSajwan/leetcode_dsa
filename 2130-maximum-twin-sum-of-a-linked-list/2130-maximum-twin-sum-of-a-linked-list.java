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
    public int pairSum(ListNode head) {
        ListNode temp = head;
        int n = 0;
        for(; temp != null ;){
            n++;
            temp = temp.next;
        }
        ListNode x = null , prev = null , after = head.next , curr = head;
        for(int i = 0 ; i < n / 2 ; i++){
            prev = curr;
            curr = after;
            after = after.next;
        }
        x = prev;
        prev = null;
        while(after != null){
            curr.next = prev;
            prev = curr;
            curr = after;
            after = after.next;
        }
        curr.next = prev;
        x.next = null;
        int maxi = 0;
        x = head;
        while(x != null){
            maxi = Math.max(maxi , x.val + curr.val);
            x = x.next;
            curr = curr.next;
        }
        return maxi;
    }
}