class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        int ans = 0;
        HashSet<Integer> s = new HashSet<>();
        for(int i : nums){
            s.add(i);
        }
        for(int i=0;i<n;i++){
            int curr = nums[i];
            int curans = 1;
            if(s.contains(curr-1)){
                continue;
            }
            while(s.contains(curr+1)){
                curr++;
                curans++;
            }
            ans = Math.max(ans, curans);
        }
        return ans;
    }
}