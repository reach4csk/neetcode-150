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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        return findBottom(root, p, q);
    }

    public static TreeNode findBottom(TreeNode current, TreeNode p, TreeNode q) {
        if (current == null) {
            return null;
        }
        
        if (current == p || current == q) {
            return current;
        }
        
        TreeNode leftNode = findBottom(current.left, p, q);
        TreeNode rightNode = findBottom(current.right, p, q);

        if (leftNode != null && rightNode != null) {
            return current;
        }

        if (leftNode != null) {
            return leftNode;
        }
        if (rightNode != null) {
            return rightNode;
        }
        if (leftNode == null && rightNode == null) {
            return null;
        }

        return current;
    }
}
