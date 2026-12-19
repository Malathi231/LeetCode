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

    int preIndex = 0;

    HashMap<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        // Store inorder values and indexes
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        // Start building the entire tree
        return helper(preorder, 0, inorder.length - 1);
    }

    public TreeNode helper(int[] preorder, int left, int right) {

        // No elements available
        if (left > right) {
            return null;
        }

        // Get root from preorder
        int val = preorder[preIndex++];

        // Create new node
        TreeNode root = new TreeNode(val);

        // Find root position in inorder
        int mid = map.get(val);

        // Create left subtree
        root.left = helper(preorder, left, mid - 1);

        // Create right subtree
        root.right = helper(preorder, mid + 1, right);

        return root;
    }
}