class Solution {
    public List<List<Integer>> threeSum(int[] A) {
        Arrays.sort(A);
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<A.length-2;i++){
            if(i>0 && A[i]==A[i-1])continue;
            int s = i+1;
            int e = A.length-1;
            while(s<e){
                int f = A[i]+A[s]+A[e];
                if(f==0){
                    List<Integer> l = new ArrayList<>(Arrays.asList(A[i],A[s],A[e]));
                    ans.add(l);
                    while(s<e && A[s]==A[s+1]){
                        s++;
                    }
                    while(s<e && A[e]==A[e-1]){
                        e--;
                    }
                    s++;
                    e--;
                }else if(f<0){
                    s++;
                }else{
                    e--;
                }
            }
        }
        return ans;
    }
}