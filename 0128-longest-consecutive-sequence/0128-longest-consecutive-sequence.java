class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int ans = 1;
        int n = nums.length;
        if(n==0){
            return 0;
        }
        for(int i=0;i<n-1;i++){
            int a = 1;
            if(nums[i]==nums[i+1]){
                continue;
            }
            while(i+1<n && nums[i]+1==nums[i+1]){
                a++;
                i++;
                while(i+1<n && nums[i]==nums[i+1]){
                    i++;
                }
            }
            ans = Math.max(a,ans);
        }
        return ans;
    }
}