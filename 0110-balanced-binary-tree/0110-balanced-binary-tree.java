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
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return true;
        }
        int l = h(root.left);
        int r = h(root.right);
        if(Math.abs(l-r)>1){
            return false;
        }
        return isBalanced(root.left) && isBalanced(root.right);
    }
    public int h(TreeNode A){
        if(A==null){
            return 0;
        }
        return 1+Math.max(h(A.left), h(A.right));
    }
}