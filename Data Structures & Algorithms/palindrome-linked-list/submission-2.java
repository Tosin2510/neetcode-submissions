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
    public boolean isPalindrome(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        ListNode middle = head;

        while(fast != null && fast.next!= null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode previous = null;
        ListNode current = slow;
        while(current!= null) {
            ListNode nextNode = current.next;
            current.next = previous;
            previous = current;
            current = nextNode;
        }

        ListNode firstPart = head;
        ListNode secondPart = previous;

        while(firstPart != null && secondPart != null) {
            if (firstPart.val != secondPart.val) {
                return false;
            }

            firstPart = firstPart.next;
            secondPart = secondPart.next;
        }

        return true;
    }
}