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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null || list2==null){
            if(list1==null){
                return list2;
            }
            else if(list2==null){
                return list1;
            }
            else{
                return null;
            }
        }
        ListNode head=new ListNode(0);
        ListNode merged = head;
        ListNode head1=list1;
        ListNode head2=list2;
        while(head1!=null && head2!=null){
            if(head1.val<=head2.val){
                merged.next=head1;
                head1=head1.next;
            }
            else{
                merged.next=head2;
                head2=head2.next;
            }
            merged=merged.next;
        }
            if(head1==null){
                merged.next=head2;
            }
            else if(head2==null){
                merged.next=head1;
            }
        return head.next;
    }
}