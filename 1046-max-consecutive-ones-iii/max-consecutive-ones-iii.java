class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0;
        int j=0;
        int ks=k;
        int maxi=0;
        while(j<nums.length){
            if(nums[j]==0){
                ks--;
            }
            while(ks<0){
                if(nums[i]==0){
                    ks++;
                }
                i++;
            }
            maxi=Math.max(maxi,j-i+1);
            j++;
        }
        return maxi;
    }
}