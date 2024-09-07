class Solution {
    public void nextPermutation(int[] A) {
        int n = A.length;
        int idx = -1;
        for(int i=n-2;i>=0;i--){
            if(A[i]<A[i+1]){
                idx = i;
                break;
            }
        }
        if(idx==-1){
            reverse(0,n-1,A);
            return;
        }
        for(int i=n-1;i>idx;i--){
            if(A[i]> A[idx]){
                swap(i,idx,A);
                break;
            }
        }
        reverse(idx+1, n-1,A);

    }
    public void reverse(int st, int e, int[]A){
        while(st<e){
            swap(st,e,A);
            st++;
            e--;
        }
    }
    public void swap(int i, int j, int[]A){
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}