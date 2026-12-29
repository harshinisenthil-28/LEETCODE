class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int[] ans=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        Arrays.fill(ans,-1);
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[i]>nums[st.peek()]){
                ans[st.pop()]=nums[i];
            }
            st.push(i);
        }
        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty() && nums[i]>nums[st.peek()]){
                ans[st.pop()]=nums[i];
            }
        }
        return ans;
    }
}