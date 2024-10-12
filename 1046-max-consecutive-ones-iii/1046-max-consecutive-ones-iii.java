class Solution {
    public int longestOnes(int[] A, int k) {
        int ans = 0;
        int cur = 0;
        for(int i=0;i<A.length;i++){
            if(A[i]==0){
                k--;
            }
            while(k<0){
                if(A[cur]==0){
                    k++;
                }
                cur++;
            }
            ans = Math.max(ans, i-cur+1);
        }
        return ans;
    }
}