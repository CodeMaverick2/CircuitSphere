class Solution {
    public int reversePairs(int[] A) {
        return f(A, 0, A.length-1);
    }
    public int f(int[] A, int s, int e){
        int count = 0;
        if(s<e){
            int m = s+(e-s)/2;
            count += f(A,s,m);
            count += f(A,m+1,e);
            count += m(A,s,m,e);
        }
        return count;
    }
    public int m(int[] A, int s, int m, int e){
        int l = s;
        int r = m+1;
        int k = 0;
        int ans = 0;
        int[] temp = new int[e-l+1];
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