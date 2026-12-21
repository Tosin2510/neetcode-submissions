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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode current = dummy;
        ListNode current1 = l1;
        ListNode current2 = l2;
        int carry = 0;

        while (current1 != null || current2 != null) {
            int x = (current1 != null) ? current1.val : 0;
            int y = (current2 != null) ? current2.val : 0;

            int sum = x + y + carry;
            carry = sum/10;

            sum = sum % 10;

            current.next = new ListNode(sum);
            current = current.next;
            if (current1 != null){
                current1 = current1.next;
            }
            if (current2 != null){
                current2 = current2.next;
            }
        }

        if (carry != 0) {
            current.next = new ListNode(carry);
        }

        return dummy.next;
    }
}
