class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans = 0;
        int n = s.length();
        HashSet<Character> st = new HashSet<>();
        int l = 0;
        int curr = 0;
        while(curr<n){
            while(st.contains(s.charAt(curr))){
                st.remove(s.charAt(l));
                l++;
            }
            st.add(s.charAt(curr));
            ans = Math.max(ans, curr-l+1);
            curr++;
        }
        return ans;
    }
}