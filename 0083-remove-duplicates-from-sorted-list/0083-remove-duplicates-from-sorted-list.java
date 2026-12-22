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
    public ListNode deleteDuplicates(ListNode temp) {
        ListNode head=temp;
        while(head!=null&&head.next!=null){
            if(head.val==head.next.val){
                ListNode dup=head.next;
                head.next=dup.next;
            }
            else head=head.next;
        }
        return temp;
    }
}