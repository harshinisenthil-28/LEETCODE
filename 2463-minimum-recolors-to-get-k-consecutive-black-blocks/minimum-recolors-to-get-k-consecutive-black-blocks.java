class Solution {
    public int minimumRecolors(String blocks, int k) {
        int min=Integer.MAX_VALUE;
        int c=0;
        int i=0;
        for(int j=0;j<blocks.length();j++){
            if(blocks.charAt(j)=='W'){
                c++;
            }
            if(j-i==k-1){
                min=Math.min(min,c);
                if(blocks.charAt(i)=='W'){
                    c--;
                }
                i++;
               
                
            }
        }
        return min;
    }
}