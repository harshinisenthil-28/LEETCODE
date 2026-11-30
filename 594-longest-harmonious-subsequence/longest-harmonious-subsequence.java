class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        int j=0;
        int sub=0;
        int c=0;
        while(j<nums.length){
            sub=nums[j]-nums[i];
            while(sub>1){
                i++;
                sub=nums[j]-nums[i];
            }
            if(sub!=0) c=Math.max(c,j-i+1);
            j++;
        }
        return c;
    }
}