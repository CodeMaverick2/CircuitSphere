class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i : nums){
            mp.put(i, mp.getOrDefault(i,0)+1);
        }
        int ans = 0;
        int mc = 0;
        for(int i : mp.keySet()){
            if(mp.get(i)>mc){
                mc = mp.get(i);
                ans = i;
            }
        }
        return ans;
    }
}