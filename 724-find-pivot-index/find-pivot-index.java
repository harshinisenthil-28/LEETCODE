class Solution {
    public int pivotIndex(int[] nums) {
        int[] prefix=new int[nums.length+1];
        prefix[0]=0;
        for(int i=1;i<=nums.length;i++){
            prefix[i]=prefix[i-1]+nums[i-1];
        }
        int ans=-1;
        for(int i=1;i<prefix.length;i++){
            if(prefix[i]-nums[i-1]==prefix[prefix.length-1]-prefix[i]){
                return i-1;
            }
        }
        return ans;
    }
}