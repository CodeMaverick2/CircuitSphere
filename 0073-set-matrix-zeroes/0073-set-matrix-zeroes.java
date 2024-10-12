class Solution {
    public void setZeroes(int[][] A) {
        int n = A.length;
        int m = A[0].length;
        int rz = 0;
        int cz = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(A[i][j]==0){
                    A[i][0] = 0;
                    A[0][j] = 0;
                    if(i==0){
                        rz++;
                    }
                    if(j==0){
                        cz++;
                    }
                }
            }
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(A[i][0]==0 || A[0][j]==0){
                    A[i][j] = 0;
                }
            }
        }
        if(rz>0){
            for(int i=0;i<m;i++){
                A[0][i] = 0;
            }
        }
        if(cz>0){
            for(int i=0;i<n;i++){
                A[i][0] = 0;
            }
        }
    }
}