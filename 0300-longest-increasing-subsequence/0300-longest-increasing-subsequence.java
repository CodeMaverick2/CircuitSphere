class Solution {
    public int lengthOfLIS(int[] nums) {
        // int n = nums.length;
        // int[] dp = new int[n];
        // int ans = 0;
        // Arrays.fill(dp,1);
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<i;j++){
        //         if(nums[j]<nums[i] && dp[j]+1>dp[i]){
        //             dp[i] = dp[j]+1;
        //         }
        //     }
        //     ans = Math.max(ans, dp[i]);
        // }
        // return ans;

        int n = nums.length;
        int [] dp = new int[n];
        int ans = 0;
        for(int current:nums){
            int i = 0;
            int j = ans;
            while(i!=j){
                int mid = (i+j)/2; 
                if(dp[mid]<current){
                    i = mid+1;
                }else{
                    j = mid;
                }
            }
            dp[i] = current;
            if(i==ans){
                ans++;
            }
        }
        return ans;
    }
}