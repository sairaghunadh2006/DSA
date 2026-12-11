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
    public static void addLeaf(TreeNode root,List<Integer> l){
        if(root == null) return;
        if(root.left == null && root.right == null) l.add(root.val);
        addLeaf(root.left,l);
        addLeaf(root.right,l);
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        addLeaf(root1,l1);
        addLeaf(root2,l2);
        return l1.equals(l2);
    }
}