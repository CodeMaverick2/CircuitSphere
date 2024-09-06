class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans = 0;
        int n = s.length();
        HashSet<Character> st = new HashSet<>();
        int l = 0;
        int curr = 0;
        int rt = 0;
        while(curr<n){
            while(st.contains(s.charAt(curr))){
                st.remove(s.charAt(l));
                l++;
                rt--;
            }
            rt++;
            st.add(s.charAt(curr));
            curr++;
            ans = Math.max(ans, rt);
        }
        return ans;
    }
}