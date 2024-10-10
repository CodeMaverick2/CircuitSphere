class Solution {
    public int majorityElement(int[] nums) {
        int cur = nums[0];
        int siz = 1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==cur){
                siz++;
            }else{
                siz--;
            }
            if(siz==0){
                cur = nums[i];
                siz = 1;
            }
        }
        return cur;
    }
}