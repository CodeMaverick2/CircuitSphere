class Pair{
    TreeNode A;
    int idx;
    Pair(TreeNode A, int idx){
        this.A = A;
        this.idx = idx;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));
        int ans = 0;
        while(!q.isEmpty()){
            int n = q.size();
            int l = 0;
            int r = 0;
            int min = q.peek().idx;
            for(int i=0;i<n;i++){
                Pair p = q.poll();
                TreeNode a = p.A;
                int idx = p.idx;
                idx -= min;
                if(i==0){
                    l = idx;
                }
                if(i==n-1){
                    r = idx;
                }
                if(a.left!=null){
                    q.add(new Pair(a.left, 2*idx+1));
                }
                if(a.right!=null){
                    q.add(new Pair(a.right, 2*idx+2));
                }
            }
            ans = Math.max(ans, r-l+1);
        }
        return ans;
    }
}