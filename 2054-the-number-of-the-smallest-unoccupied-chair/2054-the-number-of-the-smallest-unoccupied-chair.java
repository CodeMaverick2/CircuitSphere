class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n = times.length;
        Integer[] o = new Integer[n];
        for(int i=0;i<n;i++){
            o[i] = i;
        }
        Arrays.sort(o, (a, b) -> Integer.compare(times[a][0], times[b][0]));
        PriorityQueue<Integer> e = new PriorityQueue<>();
        PriorityQueue<int[]> t = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        for(int i=0;i<n;i++){
            e.offer(i);
        }
        for(int i:o){
            int a = times[i][0];
            int l = times[i][1];
            while(!t.isEmpty()&&t.peek()[0]<=a){
                e.offer(t.poll()[1]);
            }
            int s = e.poll();
            if(i==targetFriend){
                return s;
            }
            t.offer(new int[]{l, s});
        }
        return -1;
    }
}