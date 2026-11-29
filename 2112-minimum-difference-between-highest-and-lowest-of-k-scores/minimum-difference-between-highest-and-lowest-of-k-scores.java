class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int i=0;
        int min=Integer.MAX_VALUE;
        if(k==1) return 0;
        for(int j=1;j<nums.length;j++){
            if(j-i<k){
                if(j-i==k-1) min=Math.min(min,nums[j]-nums[i]);
            }
            else{
                i++;
                min=Math.min(min,nums[j]-nums[i]);
            }
        }
        return min;
    }
}