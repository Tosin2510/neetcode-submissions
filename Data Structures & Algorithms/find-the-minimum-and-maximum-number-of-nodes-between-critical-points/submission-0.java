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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ListNode  current = head.next;
        ListNode previous = head;
        int index = 0;
        int firstCriticalNodeIndex = -1;
        int previousCriticalNodeIndex = -1;
        int minimumDistance = Integer.MAX_VALUE;
        int maximumDistance = -1;

        while(current != null && current.next != null ) {
            boolean isMinimumValue = current.val < previous.val && current.val < current.next.val;
            boolean isMaximumValue = current.val > previous.val && current.val > current.next.val;

            if (isMinimumValue || isMaximumValue) {
                if (firstCriticalNodeIndex == -1) {
                    firstCriticalNodeIndex = index;
                } else {
                    maximumDistance = index - firstCriticalNodeIndex;
                    minimumDistance = Math.min(minimumDistance, index -previousCriticalNodeIndex);
                }

                previousCriticalNodeIndex = index;
            }

            previous = current;
            current = current.next;
            index++;
        }

        if (maximumDistance == -1) {
            return new int[] {-1, -1};
        }

        return new int[] {minimumDistance, maximumDistance};
    }
}
