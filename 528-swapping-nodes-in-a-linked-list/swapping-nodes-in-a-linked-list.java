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
        ListNode first = head;
        for(int i=0; i<(k-1); i++){
            first = first.next;
        }

        ListNode temp = first.next;
        ListNode sec = head;

        while(temp != null){
            temp=temp.next;
            sec=sec.next;
        }

        int tempVal = first.val;
        first.val = sec.val;
        sec.val = tempVal;

        return head;
    }
}