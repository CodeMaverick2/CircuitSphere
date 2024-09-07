class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] arr = new boolean[right+1];
        Arrays.fill(arr,true);
        for(int i=2;i*i<=right;i++){
            if(arr[i]){
                for(int j=i*i;j<=right;j+=i){
                    arr[j] = false;
                }
            }
        }
        arr[0] = false;
        arr[1] = false;
        int[] ans = {-1,-1};
        ArrayList<Integer> l = new ArrayList<>();
        for(int i=left;i<=right;i++){
            if(arr[i]){
                l.add(i);
            }
        }
        int diff = Integer.MAX_VALUE;
        for(int i=1;i<l.size();i++){
            if(l.get(i)-l.get(i-1) < diff){
                diff = l.get(i)-l.get(i-1);
                ans[0] = l.get(i-1);
                ans[1] = l.get(i);
            }
        }
        
        return ans;
    }
}