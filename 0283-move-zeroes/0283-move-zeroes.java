class Solution {
    public void moveZeroes(int[] nums) {
        int l = 1;
        int n = nums.length;
        for(int i=0;i<n;i++){
            while(nums[i]==0 && l<n){
                nums[i] = nums[l];
                nums[l] = 0;
                l++;
            }
            l = i+1;
        }
    }
}