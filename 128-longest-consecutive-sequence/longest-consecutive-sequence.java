class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }

        int maxi=0;
        int c=0;

        for(int num : set){
            if(!set.contains(num-1)){
                c=1;

                while(set.contains(num+c)){
                    c++;
                }

                maxi=Math.max(maxi,c);
            }
        }

        return maxi;
    }
}