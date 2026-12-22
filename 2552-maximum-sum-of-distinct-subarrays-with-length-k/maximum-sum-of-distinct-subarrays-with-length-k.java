class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int i=0;
        int j=0;
        long sum=0;
        long max=0;
        HashSet<Integer> set=new HashSet<>();
        while(j<nums.length){
            
            while (set.contains(nums[j])){
                sum-=nums[i];
                set.remove(nums[i]);
                i++;
            }
            set.add(nums[j]);
            sum+=nums[j];
                if(j-i+1==k){
                    max=Math.max(max,sum);
                    sum-=nums[i];
                    set.remove(nums[i]);
                    i++;
                }
            j++;
        }
        return max;
    }
}