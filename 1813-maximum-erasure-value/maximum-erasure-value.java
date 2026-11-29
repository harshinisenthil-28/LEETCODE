class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int i=0;
        int j=0;
        int sum=0;
        int maxi=0;
        HashSet<Integer> set=new HashSet<>();
        while(j<nums.length){
            while(set.contains(nums[j])){
                sum-=nums[i];
                set.remove(nums[i]);
                i++;
            }
            set.add(nums[j]);
            sum+=nums[j];
            
            maxi=Math.max(maxi,sum);
            j++;
        }
        return maxi;
    }
}