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
    int ans = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        f(root);
        return ans;
    }
    public int f(TreeNode A){
        if(A==null)return 0;
        int l = f(A.left);
        int r = f(A.right);
        int e = Math.max(A.val, Math.max(A.val+l, A.val+r));
        int i = Math.max(e, A.val+l+r);
        ans = Math.max(ans, i);
        return e;
    }
}