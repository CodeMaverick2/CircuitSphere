class Solution {
    public int[] twoSum(int[] A, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i=0;i<A.length;i++){
            int a = target - A[i];
            if(mp.containsKey(a)){
                return new int[]{mp.get(a),i};
            }
            mp.put(A[i],i);
        }
        return null;
    }
}