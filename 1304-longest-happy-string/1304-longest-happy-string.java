class Solution {
    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<P> q = new PriorityQueue<>((x, y) -> y.v-x.v);
        if(a>0){
            q.offer(new P(a, 'a'));
        }
        if(b>0){
            q.offer(new P(b, 'b'));
        }
        if(c>0){
            q.offer(new P(c, 'c'));
        }
        StringBuilder s = new StringBuilder();
        while(!q.isEmpty()){
            P f = q.poll();
            if(s.length()>=2 && s.charAt(s.length()-1)==f.c && s.charAt(s.length()-2)==f.c){
                if(q.isEmpty()){
                    break;
                }
                P sec = q.poll();
                s.append(sec.c);
                sec.v--;
                if(sec.v>0){
                    q.offer(sec);
                }
                q.offer(f);
            }else{
                s.append(f.c);
                f.v--;
                if(f.v>0){
                    q.offer(f);
                }
            }
        }
        
        return s.toString();
    }
}
class P{
    int v;
    char c;
    public P(int v, char c){
        this.v = v;
        this.c = c;
    }
}
