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
    public ListNode partition(ListNode head, int x) {
        ListNode lesserHead = new ListNode(-1);
        ListNode lesserTail = lesserHead;

        ListNode greaterHead = new ListNode(-1);
        ListNode greaterTail = greaterHead;

        ListNode temp = head;

        while(temp != null){
            if(temp.val < x){
                ListNode nodeInsert = temp;
                temp = temp.next;
                nodeInsert.next = null;

                lesserTail.next = nodeInsert;
                lesserTail = nodeInsert;
            } else{
                ListNode nodeInsert = temp;
                temp = temp.next;
                nodeInsert.next = null;

                 greaterTail.next = nodeInsert;
                greaterTail = nodeInsert;
            }
        }

        lesserTail.next = greaterHead.next;
        greaterTail.next = null;
        lesserHead = lesserHead.next;

        return lesserHead;
    }
}