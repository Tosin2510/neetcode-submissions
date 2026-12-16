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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode root = list1;
        ListNode current = list1;
        ListNode start = root;
        ListNode end = root;
        int i = 0;

        while(current != null) {
            if (i == a-1) {
                start = current;
            } else if (i == b+1) {
                end = current;
                break;
            }

            current = current.next;
            i+=1;
        }

        start.next = list2;
        ListNode tail2 = list2;

        while(tail2.next != null) {
            tail2 = tail2.next;
        }

        tail2.next = end;

        return root;
    }
}
