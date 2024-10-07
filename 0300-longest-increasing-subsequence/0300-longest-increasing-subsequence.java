class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        int ans = 0;
        for(int cur : nums){
            int i=0;
            int j=ans;
            while(i!=j){
                int m = (i+j)/2;
                if(dp[m]<cur){
                    i = m+1;
                }else{
                    j = m;
                }
            }
            dp[i] = cur;
            if(i==ans){
                ans++;
            }
        }
        return ans;
    }
}