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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count=0;
        ListNode dummy;
        ListNode temp;
        dummy=head;
        temp=head;
        while(dummy!=null){
            count++;
            dummy=dummy.next;
        }
        int m=count-n-1;
        if (m < 0) {
            return head.next;
        }
        for (int i = 0; i < m; i++) {
            temp = temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}