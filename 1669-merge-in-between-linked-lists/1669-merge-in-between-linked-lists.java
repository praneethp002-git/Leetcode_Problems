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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        int i=1;
        ListNode temp=list1;
        ListNode first=null;
        ListNode second=null;
        while(temp!=null){
             if(i==a){
                first=temp;
             }
             if(i==b){
             second=temp.next.next;
             }
            temp=temp.next;
            i++;
        }
        ListNode t=list2;
        first.next=list2;
        while(t.next!=null){
            t=t.next;
        }
      
        t.next=second;
        return list1;
    }
}