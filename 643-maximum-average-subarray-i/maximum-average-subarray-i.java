class Solution {
    public double findMaxAverage(int[] nums, int k) {
      int i=0;
      int j=0;
      double avg=0.0;
      double max=Double.NEGATIVE_INFINITY;
      int sum=0;
      while(j<nums.length){
        sum+=nums[j];
        if(j-i+1==k){
            avg=(double)sum/k;
            max=Math.max(max,avg);
            sum-=nums[i];
            i++;
        }
        j++;
      }
      return max;
    }
}