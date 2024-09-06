class Solution {
    public boolean isUgly(int n) {
        if(n<1){
            return false;
        }
        for(int i=2;i<=5;i++){
            if(i==4)continue;
            while(n%i==0){
                n /= i;
            }
        }
        return n==1;
    }
}