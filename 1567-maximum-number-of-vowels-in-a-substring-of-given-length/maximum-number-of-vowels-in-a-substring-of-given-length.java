class Solution {
    public int maxVowels(String s, int k) {
        int i=0;
        int c=0;
        int mini=0;
        for(int j=0;j<s.length();j++){
            
                if(s.charAt(j)=='a'||s.charAt(j)=='e'||s.charAt(j)=='i'||s.charAt(j)=='o'||s.charAt(j)=='u'){
                    c++;
                }
                if(j-i+1==k){
                    mini=Math.max(c,mini);
                    if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                        c--;
                    }
                    i++;
                }
        }
        return mini;
    }
}