class Solution {
    public long maxKelements(int[] a, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());
        for(int x : a){
            q.add(x);
        }
        long s = 0;
        for(int i=0;i<k;i++){
            int x = q.poll();
            s += x;
            int y = (int)Math.ceil(x/3.0);
            q.add(y);
        } 
        return s;
    }
}
