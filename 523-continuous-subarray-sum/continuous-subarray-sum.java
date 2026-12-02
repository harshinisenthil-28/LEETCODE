class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int sum=0;
        int prefix=0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(set.contains(sum%k)){
                return true;
            }
            sum=sum%k;
            set.add(prefix);
            prefix=sum;
        }
        return false;
    }
}