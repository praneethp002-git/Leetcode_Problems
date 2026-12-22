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
     public static String ans(ListNode head){
    ListNode temp=head;
    String s="";
    while(temp!=null){
      s+=temp.val;
      temp=temp.next;
    }
    return s;
 }
 public static int result(String q){
    int res=0;
    int k=0;
    StringBuilder sb=new StringBuilder(q);
    sb.reverse();
    for(int i=0;i<q.length();i++){
        res=res+((int)Math.pow(2,k)*(sb.charAt(i)-'0'));
    k++;
    }
   return res;
 }
    public int getDecimalValue(ListNode head) {
        String q=ans(head);
        int res=result(q);
        return res;
    }
}