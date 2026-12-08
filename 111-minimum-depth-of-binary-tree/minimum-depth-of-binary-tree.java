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
    public int minDepth(TreeNode root) {
        if(root == null) return 0;
        if(root.left == null && root.right == null) return 1;
        int l_h = Integer.MAX_VALUE;
        int r_h = Integer.MAX_VALUE;
        if(root.left != null) l_h = minDepth(root.left);
        if(root.right != null) r_h = minDepth(root.right);
        return 1 + Math.min(l_h,r_h);
    }
}