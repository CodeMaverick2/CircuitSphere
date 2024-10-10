class Solution {
    public void sortColors(int[] nums) {
        int l = 0;
        int n = nums.length;
        int i=0;
        int r = n-1;
        while(i<=r){
            if(nums[i]==0){
                swap(nums,i,l);
                i++;
                l++;
            }else if(nums[i]==2){
                swap(nums,i,r);
                r--;
            }else{
                i++;
            }
        }
    }
    public void swap(int[] nums, int i, int j){
        int t = nums[i];
        nums[i] = nums[j];
        nums[j] = t;
    }
}