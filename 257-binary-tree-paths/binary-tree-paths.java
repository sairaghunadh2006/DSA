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
    public void path(List<List<Integer>> l,List<Integer> v,TreeNode root){
        if(root == null) return ;
        v.add(root.val);
        if(root.left == null && root.right == null){
            l.add(new ArrayList(v));
            v.remove(v.size() - 1);
            return;
        }
        path(l,v,root.left);
        path(l,v,root.right);
        v.remove(v.size() - 1);
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> r = new ArrayList<>();
        if(root == null) return r;
        List<List<Integer>> l = new ArrayList<>();
        List<Integer> v = new ArrayList<>();
        path(l,v,root);
        for(List<Integer> a:l){
            StringBuilder sb = new StringBuilder();
            for(int i = 0;i<a.size();i++){
                if(i>0) sb.append("->");
                sb.append(a.get(i));
            }
            r.add(sb.toString());
        }
        return r;
    }
}