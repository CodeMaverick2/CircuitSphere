class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int ans = 0;
        Arrays.fill(dp,1);
        for(int i=0;i<nums.length;i++){
            int len = 0;
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    len = Math.max(dp[j],len);
                }
            }
            dp[i] = len+1;
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}