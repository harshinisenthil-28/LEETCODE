class Solution {
    public int maxSubArray(int[] nums) {
        int j=0;
        int i=0;
        int maxi=Integer.MIN_VALUE;
        int sum=0;
        while(j<nums.length){
            sum+=nums[j];
            maxi=Math.max(sum,maxi);
            while(sum<0){
                sum-=nums[i];
                i++;
            }
            j++;
        }
        return maxi;
    }
}