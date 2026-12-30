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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode current = list1;
		ListNode second = list2;
        if (list1 == null) {
            return list2;
        } else if (list2 == null) {
            return list1;
        }
		if (list2.val < list1.val) {
			current = list2;
			second = list1;
		}
        ListNode head = current;

		while (second != null) {
			ListNode stemp = second.next;
			while (current != null && current.val < second.val) {
				ListNode next = current.next;
				if (next != null && next.val < second.val) {
					current = current.next;
				} else {
					break;
				}
			}
			if (current != null) {
				ListNode temp = current.next;
				current.next = second;
				second.next = temp;
				second = stemp;
			}
		}
        return head;
    }
}