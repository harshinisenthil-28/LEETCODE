class Solution {    
    public void find(int[] nums,int start,List<List<Integer>> ans,List<Integer> res){
        
        ans.add(new ArrayList<>(res));
        for(int i=start;i<nums.length;i++){
            res.add(nums[i]);
            find(nums,i+1,ans,res);
            res.remove(res.size()-1);
        }


    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        find(nums,0,ans,new ArrayList<>());
        return ans;
    }
}