class Solution {
    public int majorityElement(int[] nums) {
        int mel = 0;
        int cnt = -1;
        for(int i=0;i<nums.length;i++){
            if(cnt<0){
                mel = nums[i];
            }
            if(mel==nums[i]){
                cnt++;
            }else{
                cnt--;
            } 
        }
        return mel;
    }
}