class Solution {
    public int countPrimes(int n) {
        boolean[] p = new boolean[n];
        Arrays.fill(p,true);
        int ans = 0;
        for(int i=2;i*i<n;i++){
            if(p[i]){
                for(int j=i*i;j<n;j+=i){
                    p[j] = false;
                }
            }
        }
        for(int i=2;i<n;i++){
            if(p[i]){
                ans++;
            }
        }
        return ans;
    }
}