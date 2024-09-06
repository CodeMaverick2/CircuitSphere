class Solution {
    public int lengthOfLongestSubstring(String s) {
        int ans = 0;
        int n = s.length();
        for(int i=0;i<n;i++){
            HashSet<Character> st = new HashSet<>();
            int ln = 1;
            st.add(s.charAt(i));
            if(ans>n-i-1){
                break;
            }
            for(int j=i+1;j<n;j++){
                if(st.contains(s.charAt(j))){
                    break;
                }
                ln++;
                st.add(s.charAt(j));
            }
            ans = Math.max(ans, ln);
        }
        return ans;
    }
}