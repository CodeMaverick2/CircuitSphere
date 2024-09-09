class Solution {
    public int findDuplicate(int[] nums) {
        int s = nums[0];
        int f = nums[0];
        int n = nums.length*nums.length;
        while(n>0){
            s = nums[s];
            f = nums[nums[f]];
            if(s==f){
                break;
            }
            n--;
        }
        s = nums[0];
        while(s!=f){
            s = nums[s];
            f = nums[f];
        }
        return s;
    }
}