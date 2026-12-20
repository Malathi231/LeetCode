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
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null) {
            return head;
        }

        // Step 1: Find length
        ListNode curr = head;
        int length = 1;

        while (curr.next != null) {
            curr = curr.next;
            length++;
        }

        // Step 2: Reduce unnecessary rotations
        k = k % length;

        if (k == 0) {
            return head;
        }

        // Step 3: Make the list circular
        curr.next = head;

        // Step 4: Find new last node
        int steps = length - k - 1;
        ListNode newLast = head;

        for (int i = 0; i < steps; i++) {
            newLast = newLast.next;
        }

        // Step 5: Find new head and break the circle
        ListNode newHead = newLast.next;
        newLast.next = null;

        return newHead;
    }
}
