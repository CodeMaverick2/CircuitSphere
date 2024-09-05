class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int e = nums1.length-1;
        n--;
        m--;
        while(n>=0 && m>=0){
            if(nums2[n]>=nums1[m]){
                nums1[e] = nums2[n];
                n--;
            }else{
                nums1[e] = nums1[m];
                m--;
            }
            e--;
        }
        while(n>=0){
            nums1[e] = nums2[n];
            n--;
            e--;
        }
    }
}