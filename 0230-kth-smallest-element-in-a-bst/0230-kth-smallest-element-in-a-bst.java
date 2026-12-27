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

    int count = 0;
    int ans = 0;

    public int kthSmallest(TreeNode root, int k) {

        inorder(root, k);

        return ans;
    }

    public void inorder(TreeNode root, int k) {

        if (root == null) {
            return;
        }

        // 1. Visit left subtree
        inorder(root.left, k);

        // Stop if kth element is already found
        if (count >= k) {
            return;
        }

        // 2. Count current node
        count++;

        if (count == k) {
            ans = root.val;
            return;
        }

        // 3. Visit right subtree
        inorder(root.right, k);
    }
}
