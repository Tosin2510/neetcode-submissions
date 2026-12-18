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
        ListNode current = head;
        List<Integer> values = new ArrayList<>();
        while(current != null) {
            values.add(current.val);
            current = current.next;
        }

        int i=0;
        int j = values.size() - 1;
        while(i < j) {
            if(!values.get(i).equals(values.get(j))) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}