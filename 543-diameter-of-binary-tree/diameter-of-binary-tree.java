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
    int ans = - 1;
    public static int height(TreeNode root){
        if(root == null) return 0;
        int l_h = height(root.left);
        int r_h = height(root.right);
        return 1 + Math.max(l_h,r_h);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        int l_h = height(root.left);
        int r_h = height(root.right);
        ans = Math.max(l_h + r_h,ans);
        diameterOfBinaryTree(root.left);
        diameterOfBinaryTree(root.right);
        return ans;
    }
}