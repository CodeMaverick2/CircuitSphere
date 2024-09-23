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
    int maxPathSum(TreeNode r) {  
    int[] m = {Integer.MIN_VALUE};  
    helper(r, m);  
    return m[0];  
}  

int helper(TreeNode n, int[] m) {  
    if (n == null) return 0;  
    int l = Math.max(0, helper(n.left, m));  
    int r = Math.max(0, helper(n.right, m));  
    m[0] = Math.max(m[0], n.val + l + r);  
    return n.val + Math.max(l, r);  
}  
}