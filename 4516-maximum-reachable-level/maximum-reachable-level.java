class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int eg=x;
        int ans=0;
        while(eg<70 && eg<100){
            if(ans+fastRate<=t){
                ans+=fastRate;
                eg++;
            }
            else{ return eg; }
            if(ans==t) return eg;
        }
        while(eg>=70 && eg<100){
            if(ans+slowRate<=t){
                ans+=slowRate; 
                eg++;
            }
            else{
                return eg;
            }
            if(ans==t) return eg;
        }
        return eg;
    }
}