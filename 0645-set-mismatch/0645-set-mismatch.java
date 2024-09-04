class Solution {
    public int[] findErrorNums(int[] nums) {
        for(int i=0;i<nums.length;i++){
            while(nums[i]!=nums[nums[i]-1]){
                swap(i,nums[i]-1, nums);
            }
        }
        int[] ans = new int[2];
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=i+1){
                ans[0] = nums[i];
                ans[1] = i+1;
                break;
            }
        }
        return ans;
    }
    public void swap(int i, int j, int[] A){
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}