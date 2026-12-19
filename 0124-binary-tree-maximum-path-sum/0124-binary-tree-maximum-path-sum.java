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

    int maxSum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {

        helper(root);

        return maxSum;
    }

    public int helper(TreeNode root) {

        // Base condition
        if (root == null) {
            return 0;
        }

        // Get left and right subtree sums
        int left = Math.max(0, helper(root.left));

        int right = Math.max(0, helper(root.right));

        // Maximum path passing through current node
        int total = left + root.val + right;

        // Update global maximum
        maxSum = Math.max(maxSum, total);

        // Return only one branch to parent
        return root.val + Math.max(left, right);
    }
}