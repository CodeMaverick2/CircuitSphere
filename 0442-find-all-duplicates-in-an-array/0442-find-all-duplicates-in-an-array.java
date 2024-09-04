class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int n = nums.length;
        for(int i=0;i<n;i++){
            while(nums[i] != nums[nums[i]-1]){
                swap(i, nums[i]-1,nums);
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]!=i+1){
                ans.add(nums[i]);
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