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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode d=head;
        int c=0;
        while(d!=null){
            c++;
            d=d.next;
        }
       int p=c-k+1;
    //    if(p==k) return head;
       ListNode first=head;
       ListNode second=head;
       int i=1;
       while(second!=null&&i<p){
           second=second.next;
           i++;
       }
       int o=1;
        while(first!=null&&o<k){
           first=first.next;
           o++;
       }
       int temp=first.val;
       first.val=second.val;
       second.val=temp;
       return head;
    }
}