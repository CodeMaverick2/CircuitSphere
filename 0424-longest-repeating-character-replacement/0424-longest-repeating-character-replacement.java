class Solution {
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int ans = 0;
        int st = 0;
        int curr = 0;
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'A']++;
            curr = Math.max(curr, arr[s.charAt(i)-'A']);
            while((i-st+1)-curr>k){
                arr[s.charAt(st)-'A']--;
                st++;
            }
            ans = Math.max(ans, i-st+1);
        }
        return ans;
    }
}