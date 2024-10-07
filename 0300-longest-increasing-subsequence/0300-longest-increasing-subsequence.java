class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        int ans = 0;
        for(int x : nums){
            int i = 0;
            int j = ans;
            while(i!=j){
                int mid = (i+j)/2;
                if(dp[mid]<x){
                    i = mid+1;
                }else{
                    j = mid;
                }
            }
            dp[i] = x;
            if(i==ans){
                ans++;
            }
        }
        return ans;
    }
}