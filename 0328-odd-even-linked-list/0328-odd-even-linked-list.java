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
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode f = head , s = head.next , y = null , x = s;
        while(f != null && s != null){
            f.next = s.next;
            y = f;
            f = s.next;
            if(f == null) break;
            s.next = f.next;
            s = f.next;
        }
        if(f == null) y.next = x;
        else if(s == null) f.next = x;
        return head;
    }
}