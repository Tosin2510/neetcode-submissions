/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null && q == null) {
            return true;
        }
        
        Queue<TreeNode> queue1 = new LinkedList<>();
        Queue<TreeNode> queue2 = new LinkedList<>();
        queue1.offer(p);
        queue2.offer(q);

        while (!queue1.isEmpty() && !queue2.isEmpty()) {
            TreeNode current1 = queue1.poll();
            TreeNode current2 = queue2.poll();

            if (current1 == null && current2 == null) continue;

            if (current1 == null || current2 == null || current1.val != current2.val) {
                return false;
            }

            queue1.offer(current1.left);
            queue2.offer(current2.left);

            queue1.offer(current1.right);
            queue2.offer(current2.right);
        }

        return queue1.isEmpty() && queue2.isEmpty();
    }
}
