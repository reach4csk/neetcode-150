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
        int counter = 0;
        ListNode current = head;

        while(current != null) {
            counter++;
            current = current.next;
        }

        int removeIndexNode = counter - n;
        if (removeIndexNode == 0) {
            return head.next;
        }

        counter = 0;
        current = head;

        while(counter < removeIndexNode - 1) {
            current = current.next;
            counter++;
        }

        ListNode deleteNode = current.next;
        ListNode nextNode = deleteNode.next;
        current.next = nextNode;

        return head;
    }
}
