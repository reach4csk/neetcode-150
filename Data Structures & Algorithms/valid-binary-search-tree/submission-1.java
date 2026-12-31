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
    record Ancestor(int value, boolean leftSubtree) {}

    public boolean isValidBST(TreeNode root) {
        Deque<Ancestor> rootStack = new ArrayDeque<>();

        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode current,
                             long lowerBound,
                             long upperBound) {
        if (current == null) {
            return true;
        }

        if (current.val <= lowerBound || current.val >= upperBound) {
            return false;
        }

        boolean leftValid = validate(current.left, lowerBound, current.val);

        boolean rightValid = validate(current.right, current.val, upperBound);

        return leftValid && rightValid;
    }
}
