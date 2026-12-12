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
    public boolean isCousins(TreeNode root, int x, int y) {
        if (root == null) {
            return false;
        }

        return findLevel(root, x, 0) == findLevel(root, y, 0)
            && findParent(root, x) != findParent(root, y);
    }

    public int findLevel(TreeNode root, int val, int level) {
        if (root == null) {
            return -1;
        }

        if (root.val == val) {
            return level;
        }

        int left = findLevel(root.left, val, level + 1);

        if (left != -1) {
            return left;
        }

        return findLevel(root.right, val, level + 1);
    }

    public TreeNode findParent(TreeNode root, int val) {
        if (root == null) {
            return null;
        }

        if ((root.left != null && root.left.val == val) ||
            (root.right != null && root.right.val == val)) {
            return root;
        }

        TreeNode left = findParent(root.left, val);

        if (left != null) {
            return left;
        }

        return findParent(root.right, val);
    }
}