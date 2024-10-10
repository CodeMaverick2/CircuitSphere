class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        int ans = 0;
        HashSet<Integer> s = new HashSet<>();
        for(int i : nums){
            s.add(i);
        }
        for(int i=0;i<n;i++){
            int cur = 1;
            int a = nums[i];
            if(s.contains(a-1)){
                continue;
            }
            while(s.contains(a+1)){
                cur++;
                a++;
            }
            ans = Math.max(ans, cur);
        }
        return ans;
    }
}