class Solution {
    public boolean checkValidString(String s) {
        boolean[][] dp=new boolean[s.length()+1][s.length()+1];
        dp[0][0]=true;
        for(int i=1;i<=s.length();i++){
            char ch=s.charAt(i-1);
            for(int j=0;j<=s.length();j++){
                if(ch=='('){
                    if(j>0){
                        dp[i][j]=dp[i-1][j-1];
                    }
                    else{
                        dp[i][j]=false;
                    }
                    
                }
                else if(ch==')'){
                    if(j<s.length()) dp[i][j]=dp[i-1][j+1];
                }
                else{
                    if(j>0){
                        dp[i][j] |=dp[i-1][j-1];
                    }
                    dp[i][j] |=dp[i-1][j];
                    if(j<s.length()){
                        dp[i][j] |=dp[i-1][j+1];
                    }
                }
            }
        }
        return dp[s.length()][0];
    }
}