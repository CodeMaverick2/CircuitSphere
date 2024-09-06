class Solution {
    public int longestOnes(int[] A, int k) {
        int n = A.length;
        int ans = 0;
        int i=0;
        int sw = 0;
        while(i<n){
            if(A[i]==0){
                k--;
            }
            while(k<0){
                if(A[sw]==0){
                    k++;
                }
                sw++;
            }
            ans = Math.max(ans, i-sw+1);
            i++;
        }
        return ans;
    }
}