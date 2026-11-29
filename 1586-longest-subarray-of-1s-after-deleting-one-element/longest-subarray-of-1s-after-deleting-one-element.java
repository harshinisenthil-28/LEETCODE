class Solution {
    public int longestSubarray(int[] nums) {
        int i=0;
        int j=0;
        int c=0;
        int zero=0;
        int maxi=0;
        while(j<nums.length){
            if(nums[j]==0){
                zero++;
            }
            while(zero>1){
                if(nums[i]==0){
                    zero--;
                }
                i++;
            }
            c=j-i+1;
            maxi=Math.max(maxi,c);
            j++;
        }
        return maxi-1;
    }
}