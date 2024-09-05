class Solution {
    public List<List<Integer>> fourSum(int[] A, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(A);
        int n = A.length;
        for(int i=0;i<n-3;i++){
            if(i>0 && A[i]==A[i-1])continue;
            for(int j=i+1;j<n-2;j++){
                if(j>i+1 && A[j]==A[j-1])continue;
                int s = j+1;
                int e = n-1;
                while(s<e){
                    long sum = (long)A[i]+A[j]+A[s]+A[e];
                    if(sum==target){
                        ans.add(new ArrayList<>(Arrays.asList(A[i],A[j],A[s],A[e])));
                        while(s<e && A[s]==A[s+1]){
                            s++;
                        }
                        while(s<e && A[e]==A[e-1]){
                            e--;
                        }
                        s++;
                        e--;
                    }else if(sum<target){
                        s++;
                    }else{
                        e--;
                    }
                }
            }
        }
        return ans;
    }
}