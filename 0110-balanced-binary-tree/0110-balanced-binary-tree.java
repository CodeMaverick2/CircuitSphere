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
        if(root==null)return true;
        if(f(root)==-1)return false;
        return true;
    }
    public int f(TreeNode A){
        if(A==null)return 0;
        int l = f(A.left);
        int r = f(A.right);
        if(l==-1 || r==-1)return-1;
        if(Math.abs(l-r)>1)return -1;
        return Math.max(l,r)+1;
    }
}