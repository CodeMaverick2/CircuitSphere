class Solution {
    public int distinctPrimeFactors(int[] A) {
        int max = A[0];
        for(int i : A){
            max = Math.max(i, max);
        }
        int[] spf = new int[max+1];
        for(int i=0;i<=max;i++){
            spf[i] = i;
        }
        for(int i=2;i*i<=max;i++){
            if(spf[i]!=i)continue;
            for(int j=i*i;j<=max;j+=i){
                spf[j] = i;
            }
        }
        HashSet<Integer> s = new HashSet<>();
        for(int i : A){
            while(i!=1){
                s.add(spf[i]);
                i /= spf[i];
            }
        }
        return s.size();
    }
}