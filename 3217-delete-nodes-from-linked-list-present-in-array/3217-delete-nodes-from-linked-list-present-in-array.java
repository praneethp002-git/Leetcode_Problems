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
    public ListNode modifiedList(int[] nums, ListNode head) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<nums.length;i++){
               hs.add(nums[i]);
        }
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
           
            if(hs.contains(temp.val)){
                if(prev==null){
                    ListNode d=temp;
                    temp=temp.next;
                    head=temp;
                    d.next=null;
                }
                else if(temp.next==null){
                    prev.next=null;
                    temp=temp.next;
                }
                else {
                    ListNode d=temp;
                    prev.next=d.next;
                    temp=temp.next;
                }
            }else {prev=temp;
            temp=temp.next;}
        
       

        }
        return head;
    }
}