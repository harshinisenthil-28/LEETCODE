class Solution {
    public int[] runningSum(int[] nums) {
        int[] arr=new int[nums.length];
        int n=0;
        for(int i=0;i<nums.length;i++){
            n+=nums[i];
            arr[i]=n;
        }
        return arr;
    }
}