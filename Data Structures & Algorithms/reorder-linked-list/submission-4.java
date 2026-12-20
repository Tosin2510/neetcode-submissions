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
    public void reorderList(ListNode head) {
        if (head == null) {
            return;
        }

        List<ListNode> arrayList = new ArrayList<>();
        ListNode current =  head;
        while (current != null) {
            arrayList.add(current);
            current = current.next;
        }

        int i=0;
        int j = arrayList.size() -1;

        while(i < j) {
            arrayList.get(i).next = arrayList.get(j);
            i++;

            if (i == j) break;
            arrayList.get(j).next = arrayList.get(i);
            j--;
        }

        arrayList.get(i).next = null;
    }
}
