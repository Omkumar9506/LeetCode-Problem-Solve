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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] result = new ListNode[k];
        int index = 0;
        ListNode temp = head;
        int len = 0;

        while(temp != null){
            len++;
            temp = temp.next;
        }

        int baseSize = (len / k);
        int extraNode = (len % k);

        ListNode prev = null;
        ListNode curr = head;

        for(int i=0; i<k; i++){
            if(curr == null){
                result[i] = curr;
                continue;
            }

            result[i] = curr;
            int width = baseSize + (extraNode > 0 ? 1 : 0);
            extraNode--;

            for(int j=0; j<width; j++){
                prev = curr;
                curr = curr.next;
            }

            prev.next = null;
            prev = null;
        }
        return result;
    }
}