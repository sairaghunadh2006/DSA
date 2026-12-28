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
    int left(TreeNode root){
        int h = 0;
        while(root != null){
            root = root.left;
            h++;
        }
        return h;
    }
    int right(TreeNode root){
        int h = 0;
        while(root != null){
            root = root.right;
            h++;
        }
        return h;
    }
    public int countNodes(TreeNode root) {
        if(root == null) return 0;
        int l = left(root);
        int r = right(root);
        if(l == r){
            return (1<<l) - 1;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}