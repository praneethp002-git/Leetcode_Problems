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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode len =head;
        int l=0;
        while(len!=null){
            len=len.next;
            l++;
        }if(l!=0){
        k=k%l;}
        int p=0;
        while(p<k){
            ListNode temp=head;
            if(temp!=null&&temp.next!=null){
            while(temp.next.next!=null){
                temp=temp.next;
            }
            ListNode dummy= temp.next;
            dummy.next=head;
            head=dummy;
            temp.next=null;}
             p++;
        }
        return head;
    }
}