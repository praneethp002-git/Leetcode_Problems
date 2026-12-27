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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp=head;
        while(temp.next!=null){
            int ins=0;
            int x=temp.val;
            int y=temp.next.val;
            for(int i=(int)Math.min(x,y);i>0;i--){
                if(x%i==0&&y%i==0){
                   ins=i;
                   break;
                }
            }
            ListNode newNode=new ListNode(ins);
            ListNode dum=temp.next;
            temp.next=newNode;
            newNode.next=dum;
            temp=dum;
        }
        return head;
    }
}