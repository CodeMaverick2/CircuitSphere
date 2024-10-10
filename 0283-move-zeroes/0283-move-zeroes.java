class Solution {
    public void moveZeroes(int[] nums) {
        int np = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                nums[np++] = nums[i];
            }
        }
        for(int i=np;i<n;i++){
            nums[i] = 0;
        }
    }
}