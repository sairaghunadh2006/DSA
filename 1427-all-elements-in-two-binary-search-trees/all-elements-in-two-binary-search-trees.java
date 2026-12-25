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
    public static void p_l(TreeNode root,Stack<TreeNode> st){
        while(root != null){
            st.push(root);
            root = root.left;
        }
    }
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        Stack<TreeNode> s1 = new Stack<>(),s2 = new Stack<>();
        List<Integer> l = new ArrayList<>();
        p_l(root1,s1);
        p_l(root2,s2);
        while(!s1.isEmpty() || !s2.isEmpty()){
            if(s1.isEmpty() || (!s2.isEmpty() && s2.peek().val < s1.peek().val)){
                TreeNode t = s2.pop();
                l.add(t.val);
                if(t.right != null) p_l(t.right,s2);
            }
            else{
                TreeNode t = s1.pop();
                l.add(t.val);
                if(t.right != null) p_l(t.right,s1);
            }
        }
        return l;
    }
}