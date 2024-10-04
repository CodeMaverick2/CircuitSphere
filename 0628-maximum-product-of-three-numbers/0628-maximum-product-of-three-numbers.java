class Solution {
    public int maximumProduct(int[] A) {
        int ma = Integer.MIN_VALUE;
        int mb = Integer.MIN_VALUE;
        int mc = Integer.MIN_VALUE;
        int wa = Integer.MAX_VALUE;
        int wb = Integer.MAX_VALUE;
        for(int i=0;i<A.length;i++){
            if(A[i]>ma){
                mc = mb;
                mb = ma;
                ma = A[i];
            }else if(A[i]>mb){
                mc = mb;
                mb = A[i];
            }else if(A[i]>mc){
                mc = A[i];
            }
            if(A[i]<wa){
                wb = wa;
                wa = A[i];
            }else if(A[i]<wb){
                wb = A[i];
            }
        }
        return Math.max(ma*mb*mc, ma*wa*wb);
    }
}