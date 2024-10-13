class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        Queue<int[]> q = new PriorityQueue<>((a, b) -> a[0]-b[0]);
        int mx = Integer.MIN_VALUE;
        int mn = Integer.MAX_VALUE;
        int[] ans = new int[2];

        for(int i=0;i<nums.size();i++){
            int t = nums.get(i).get(0);
            mx = Math.max(t, mx);
            q.offer(new int[]{t, i, 0});
        }
        mn = q.peek()[0];
        ans[0] = mn;
        ans[1] = mx;
        while(q.size()==nums.size()){
            int[] t = q.poll();
            if(nums.get(t[1]).size()>t[2]+1){
                q.offer(new int[]{nums.get(t[1]).get(t[2]+1), t[1], t[2]+1});
                mn = q.peek()[0];
                mx = Math.max(mx, nums.get(t[1]).get(t[2]+1));
                if(mx-mn < ans[1]-ans[0]){
                    ans[0] = mn;
                    ans[1] = mx;
                }
            }
        }
        return ans;
    }
}