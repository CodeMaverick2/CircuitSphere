class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans = 0;
        int cur = 0;
        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(cur));
                cur++;
            }
            set.add(s.charAt(i));
            ans = Math.max(ans, i-cur+1);
        }
        return ans;
    }
}