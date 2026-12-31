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

        return validate(root, rootStack);
    }

    private boolean validate(TreeNode current,
                             Deque<Ancestor> rootStack) {

        if (current == null) {
            return true;
        }

        // Validate against all ancestors
        for (Ancestor ancestor : rootStack) {

            if (ancestor.leftSubtree()
                    && current.val >= ancestor.value()) {
                return false;
            }

            if (!ancestor.leftSubtree()
                    && current.val <= ancestor.value()) {
                return false;
            }
        }

        // Traverse left subtree
        rootStack.push(new Ancestor(current.val, true));

        boolean leftValid = validate(current.left, rootStack);

        rootStack.pop();

        // Traverse right subtree
        rootStack.push(new Ancestor(current.val, false));

        boolean rightValid = validate(current.right, rootStack);

        rootStack.pop();

        return leftValid && rightValid;
    }
}
