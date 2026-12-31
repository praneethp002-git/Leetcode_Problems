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
    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode slow=head;
        ListNode fast=head.next;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode second=slow.next;
        slow.next=null;
        ListNode l=sortList(head);
        ListNode r=sortList(second);
        return merge(l,r);
    }
    public static ListNode merge(ListNode l,ListNode r){
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        while(l!=null&&r!=null){
            if(l.val<=r.val){
                curr.next=l;
                curr=l;
                l=l.next;
            }
            else {
                curr.next=r;
                curr=r;
                r=r.next;
            }

        }
        if(l!=null) curr.next=l;
        else if(r!=null) curr.next=r;
        return dummy.next;
    }
}