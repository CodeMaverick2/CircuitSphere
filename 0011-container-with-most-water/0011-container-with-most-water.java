class Solution {
    public int maxArea(int[] A) {
        int l = 0;
        int r = A.length-1;
        int ans = 0;
        while(l<r){
            int h = Math.min(A[l],A[r]);
            int w = r-l;
            ans = Math.max(ans, h*w);
            if(A[l]<=A[r]){
                l++;
            }else{
                r--;
            }
        }
        return ans;
    }
}