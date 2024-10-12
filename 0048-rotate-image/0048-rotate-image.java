class Solution {
    public void rotate(int[][] A) {
        int n = A.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int t = A[i][j];
                A[i][j] = A[j][i];
                A[j][i] = t;
            }
        }
        for(int i=0;i<n;i++){
            rev(A,i);
        }
    }
    public void rev(int[][] A, int i){
        int s = 0;
        int e = A.length-1;
        while(s<e){
            int t = A[i][s];
            A[i][s] = A[i][e];
            A[i][e] = t;
            s++;
            e--;
        }
    }
}