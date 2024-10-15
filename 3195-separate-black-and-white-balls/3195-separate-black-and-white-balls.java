class Solution {
    public long minimumSteps(String s) {
        long swaps = 0;
        int l = 0;
        int r = s.length()-1;
        while(l<r){
            if(s.charAt(l)=='1'){
                if(s.charAt(r)=='0'){
                    swaps += r-l;
                    l++;
                }
                r--;
            }else{
                if(s.charAt(r)=='1'){
                    r--;
                }
                l++;
            }
        }
        return swaps;
    }
}