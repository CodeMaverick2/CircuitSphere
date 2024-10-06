class Solution {
    int[][] dp;
    public int lengthOfLIS(int[] nums) {
    //    int n = nums.length;
    //    int[] dp = new int[n];
    //    int ans = 1;
    //    Arrays.fill(dp,1);
    //    for(int i=0;i<n;i++){
    //         for(int j=0;j<i;j++){
    //             if(nums[j]<nums[i]){
    //                 if(dp[j]+1>dp[i]){
    //                     dp[i] = dp[j]+1;
    //                 }
    //             }
    //         }
    //         ans = Math.max(ans, dp[i]);
    //    } 
    //    return ans;
        int n = nums.length;
        dp = new int[n+1][n+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(nums, 0, -1);
    }
    public int f(int[] A, int idx, int prev){
        if(idx==A.length){
            return 0;
        }
        if(dp[idx][prev+1]!=-1){
            return dp[idx][prev+1];
        }
        int a = f(A,idx+1,prev);
        int b = 0;
        if(prev==-1 || A[idx]>A[prev]){
            b = 1+f(A,idx+1,idx);
        }
        return dp[idx][prev+1] =  Math.max(a,b);
    }
}