class Solution {
    public void moveZeroes(int[] nums) {
        int l = 1;
        for(int i=0;i<nums.length-1;i++){
            while(nums[i]==0 && l<nums.length){
                nums[i] = nums[l];
                nums[l] = 0;
                l++;
            }
            l = i+1;
        }
    }
}