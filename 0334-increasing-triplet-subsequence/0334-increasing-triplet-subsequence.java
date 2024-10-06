class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        int[] suf = new int[n];
        for(int i=0;i<n;i++){
            pre[i] = nums[i];
            if(i!=0){
                pre[i] = Math.min(pre[i], pre[i-1]);
            }
        }
        for(int i=n-1;i>=0;i--){
            suf[i] = nums[i];
            if(i!=n-1){
                suf[i] = Math.max(suf[i],suf[i+1]);
            }
        }
        for(int i=1;i<n-1;i++){
            if(pre[i-1]<nums[i] && nums[i]<suf[i+1]){
                return true;
            }
        }
        return false;
    }
}