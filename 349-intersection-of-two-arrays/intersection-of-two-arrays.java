class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set=new HashSet<>();
        for( int i=0;i<nums1.length;i++){
            set.add(nums1[i]);
        }
        HashSet<Integer> set1=new HashSet<>();
        for(int i=0;i<nums2.length;i++){
            set1.add(nums2[i]);
        }
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i:set){
            if(set1.contains(i)){
                arr.add(i);
            }
        }
        int[] ans=new int[arr.size()];
        for(int i=0;i<arr.size();i++){
            ans[i]=arr.get(i);
        }
        return ans;
    }
}