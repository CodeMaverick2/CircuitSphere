class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        arr[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--){
            arr[i] = Math.max(arr[i+1], nums[i]);
        }
        int l = 0;
        int r = 0;
        int ans = 0;
        while(r<n) {
            while(l<r && nums[l]>arr[r]){
                l++;
            }
            ans = Math.max(ans, r-l);
            r++;
        }
        return ans;
    }
}