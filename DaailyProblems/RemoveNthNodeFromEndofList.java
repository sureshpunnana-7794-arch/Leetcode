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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null) return null;
        int c=0;
        ListNode l=head;
        while(l!=null){
            l=l.next;
            c++;
        } 
        if(n>=c)
           return head.next;
        int idx=c-n;
        ListNode t=head;
        for(int i=1;i<idx;i++){
            t=t.next;
        }
        t.next=t.next.next;
        return head;

    }
}