
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode temp = head;

        while (temp != null) {

            if (temp.next != null &&
                temp.val == temp.next.val) {

                // Skip all duplicate nodes
                while (temp.next != null &&
                       temp.val == temp.next.val) {
                    temp = temp.next;
                }

                // Remove duplicate nodes
                prev.next = temp.next;
            }
            else {
                // Move prev if node is unique
                prev = prev.next;
            }

            // Move temp forward
            temp = temp.next;
        }

        return dummy.next;
    }
}
