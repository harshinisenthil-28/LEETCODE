class Solution {
    public String replaceDigits(String s) {
        String st="";
        for(int i=0;i<s.length();i++){
            if(i>0 && Character.isDigit(s.charAt(i))){
                st+=(char)(s.charAt(i-1)+s.charAt(i)-'0');
            }
            else{
                st+=s.charAt(i);
            }
        }
        return st;
    }
}