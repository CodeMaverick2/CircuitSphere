class Solution {
  public int[] prevPermOpt1(int[] arr) {
         int nums[] = arr;
        int i = nums.length - 2;
        while (i >= 0 && nums[i + 1] >= nums[i]) {
            i--;
        }
        if(i<0)
        return arr;
            int j = nums.length - 1;
            while (nums[j] >= nums[i]||(nums[j]==nums[j-1])) { //handle duplicates 
                j--;
            }
            swap(nums, i, j);
        return nums;
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}