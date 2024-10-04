class Solution {
    public boolean isReachable(int x, int y) {
        while(x%2==0){
            x /= 2;
        }
        while(y%2==0){
            y /= 2;
        }
        while(x!=y){
            if(x>y){
                x -= y;
            }else{
                y -= x;
            }
        }
        if(x==1 && y==1){
            return true;
        }
        return false;
    }
}