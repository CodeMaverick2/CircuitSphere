class Solution {
    public int trap(int[] A) {
        int ans = 0;
        int l=0,lm=0,rm=0;
        int r = A.length-1;
        while(l<r){
            if(A[l]<=A[r]){
                if(A[l]>=lm){
                    lm = A[l];
                }else{
                    ans += lm-A[l];
                }
                l++;
            }else{
                if(A[r]>=rm){
                    rm = A[r];
                }else{
                    ans += rm - A[r];
                }
                r--;
            }
        }
        return ans;
    }
}