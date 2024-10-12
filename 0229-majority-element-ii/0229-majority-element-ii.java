class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1 = 0;
        int c2 = 0;
        int ea = Integer.MIN_VALUE;
        int eb = Integer.MIN_VALUE;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(c1==0 && eb!=nums[i]){
                c1 = 1;
                ea = nums[i];
            }else if(c2==0 && ea!=nums[i]){
                c2 = 1;
                eb = nums[i];
            }else if(nums[i]==ea){
                c1++;
            }else if(nums[i]==eb){
                c2++;
            }else{
                c1--;
                c2--;
            }
        }
        List<Integer> ans = new ArrayList<>();
        c1 = 0;
        c2 = 0;
        for(int i=0;i<n;i++){
            if(ea==nums[i]){
                c1++;
            }else if(eb==nums[i]){
                c2++;
            }
        }
        if(c1 > n/3){
            ans.add(ea);
        }
        if(c2 > n/3){
            ans.add(eb);
        }
        return ans;
    }
}