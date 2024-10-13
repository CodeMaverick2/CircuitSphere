class CustomStack {
    ArrayList<Integer> s;
    int[] inc;
    int max;
    public CustomStack(int maxSize) {
        this.max = maxSize;
        s = new ArrayList<>();
        inc = new int[maxSize];
    }

    public void push(int x) {
        if(s.size()<max){
            s.add(x);
            inc[s.size()-1] = 0;
        }
    }

    public int pop(){
        if (s.isEmpty()){
            return -1;
        }
        int idx = s.size()-1;
        int res = s.get(idx)+inc[idx];
        s.remove(idx);
        if(idx>0){
            inc[idx-1] += inc[idx];
        }
        return res;
    }

    public void increment(int k, int val){
        if(!s.isEmpty()){
            int idx = Math.min(k, s.size())-1;
            inc[idx] += val;
        }
    }
}
