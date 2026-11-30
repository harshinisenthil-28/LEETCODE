class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int i=0;
        int j=0;
        int c=0;
        int mul=1;
        if(k==0 || k==1) return 0;
        while(j<nums.length){
            mul*=nums[j];
            while(mul>=k){
                mul=mul/nums[i];
                i++;
            }
            c+=j-i+1;
            j++;
        }
        return c;
    }
}