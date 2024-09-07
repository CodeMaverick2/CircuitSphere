class Solution {
    public int sumFourDivisors(int[] nums) {
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            int[] a = cd(nums[i]);
            if(a[0]==4){
                ans += a[1];
            }
        }
        return ans;
    }
    public int[] cd(int A){
        int ans = 0;
        int sum = 0;
        for(int i=1;i*i<=A;i++){
            if(A%i==0){
                ans+=2;
                sum += i+A/i;
            }
            if(i*i==A){
                ans--;
                sum -= i;
            }
            if(ans>4){
                break;
            }
        }
        int[] a = new int[2];
        a[0] = ans;
        a[1] = sum;
        return a;
    }
}