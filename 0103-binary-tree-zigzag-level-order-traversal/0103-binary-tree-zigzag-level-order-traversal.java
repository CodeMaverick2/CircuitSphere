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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null)return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean tu = false;
        while(!q.isEmpty()){
            int n = q.size();
            List<Integer> a = new ArrayList<>();
            for(int i=0;i<n;i++){
                TreeNode p = q.poll();
                if(p.left!=null){
                    q.add(p.left);
                }
                if(p.right!=null){
                    q.add(p.right);
                }
                a.add(p.val);
            }
            int s = 0;
            int e = a.size()-1;
            if(tu){
                tu = false;
                while(s<e){
                    int temp = a.get(s);
                    a.set(s, a.get(e));
                    a.set(e,temp);
                    s++;
                    e--;
                }
            }else{
                tu = true;
            }
            ans.add(a);
        }
        return ans;
    }
}