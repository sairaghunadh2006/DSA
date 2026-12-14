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
    static int ans;
    public int maxSum(TreeNode root){
        if(root == null) return 0;
        int l = maxSum(root.left);
        int r = maxSum(root.right);
        if(l<0) l = 0;
        if(r<0) r = 0;
        ans = Math.max(ans,root.val + l + r);
        return root.val + Math.max(l,r);
    }
    public int maxPathSum(TreeNode root) {
        if(root == null) return 0;
        ans = Integer.MIN_VALUE;
        maxSum(root);
        return ans;
    }
}