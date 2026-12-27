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

    int prev = -1;
    int min = Integer.MAX_VALUE;

    public int getMinimumDifference(TreeNode root) {

        inorder(root);

        return min;
    }

    public void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        // 1. Visit left subtree
        inorder(root.left);

        // 2. Process current node
        if (prev != -1) {
            min = Math.min(min, root.val - prev);
        }

        prev = root.val;

        // 3. Visit right subtree
        inorder(root.right);
    }
}
