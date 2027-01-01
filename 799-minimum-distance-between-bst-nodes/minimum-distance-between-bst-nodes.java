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
    private int minNum = Integer.MAX_VALUE;
    private Integer prev = null;  

    private void minDIFF(TreeNode root) {
        if (root == null) return;
        minDIFF(root.left);

        if (prev != null) {
            minNum = Math.min(minNum, root.val - prev);
        }
        prev = root.val; 

        minDIFF(root.right);
    }

    public int minDiffInBST(TreeNode root) {
        minDIFF(root);
        return minNum;
    }
}