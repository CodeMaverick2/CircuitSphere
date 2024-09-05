class Solution {
    public void rotate(int[][] A) {
        int n = A.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                swap(i,j,A);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<n/2;j++){
                int temp = A[i][j];
                A[i][j] = A[i][n-j-1];
                A[i][n-j-1] = temp;
            }
        }
    }
    public void swap(int i, int j, int[][]A){
        int temp = A[i][j];
        A[i][j] = A[j][i];
        A[j][i] = temp;
    }
}