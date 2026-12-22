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
    public static int length(ListNode head){
        ListNode temp=head;
        int c=0;
        while(temp!=null){
            c++;
            temp=temp.next;
        }
        return c;
    }
   public static ListNode middle(ListNode head,int c){
    ListNode m=head;
   for(int i=0;i<c/2;i++){
       m=m.next;

   }
   return m;
   }
    public ListNode middleNode(ListNode head) {
       int len=length(head);
       ListNode r=middle(head,len);
       return r;
    }
}