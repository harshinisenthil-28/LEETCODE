class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int i=0;
        int j=0;
        int cost=0;
        int maxi=0;
        int surya=0;
        while(j<t.length()){
            if(s.charAt(j)!=t.charAt(j)){
                cost+=Math.abs(s.charAt(j)-t.charAt(j));
            }
            while(cost>maxCost){
                cost-=Math.abs(s.charAt(i)-t.charAt(i));
                i++;
            }
            surya=j-i+1;
            maxi=Math.max(maxi,surya);
            j++;
        }
        return maxi;
    }
}