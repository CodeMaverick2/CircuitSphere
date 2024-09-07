class Solution {
    HashSet<Integer> s;
    public int distinctPrimeFactors(int[] nums) {
        s = new HashSet<>();
        for(int i : nums){
            f(i);
        }
        return s.size();
    }
    public void f(int A){
        int i=2;
        while(A!=1){
            while(A%i==0){
                s.add(i);
                A /=i;
            }
            i++;
        }
    }
}