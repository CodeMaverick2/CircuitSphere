class Solution {
    public int minSubarray(int[] nums, int p) {
        Map<Integer, Integer> mp = new HashMap<>();
        int n = nums.length;
        int total = 0;
        long sums = 0;
        for(int i=0; i<n; i++) {
           total+=nums[i];
           total=total%p;
        }
        int rest = total;
        if(rest==0)
        return 0;
        int sum = 0;
        int ans = n;
        for(int i=0;i<n;i++){
            sum = (sum%p+nums[i]%p)%p;
            if(sum==rest)
            ans = Math.min(ans, i+1);
            int rq = (p+sum-rest)%p;
            if(mp.containsKey(rq)) {
                ans = Math.min(ans, i-mp.get(rq));
            }
            mp.put(sum, i);
        }
        return (ans==n) ? -1 : ans;
    }
}