class Solution {
    int mod = (int)(1e9+7);
    public int reversePairs(int[] A) {
        return m(0,A.length-1,A);
    }
    public int m(int s, int e, int[]A){
        int ans = 0;
        if(s<e){
            int mid = s+(e-s)/2;
            ans += m(s,mid,A);
            ans += m(mid+1,e,A);
            ans += ms(s,mid,e,A);
        }
        return ans;
    }
    public int ms(int s, int m, int e, int[]A){
        int l = s;
        int r= m+1;
        int[] temp = new int[e-s+1];
        int ans = 0;
        while(l<=m && r<=e){
            if(A[l]<=2L*A[r]){
                l++;
            }else{
                ans += m-l+1;
                r++;
            }
        }
        l = s;
        r = m+1;
        int k=0;
        while(l<=m && r<=e){
            if(A[l]<=A[r]){
                temp[k++] = A[l++];
            }else{
                temp[k++] = A[r++];
            }
        }
        while(l<=m){
            temp[k++] = A[l++];
        }
        while(r<=e){
            temp[k++] = A[r++];
        }
        for(int i=s;i<=e;i++){
            A[i] = temp[i-s];
        }
        return ans;
    }
}