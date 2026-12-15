class Solution {
    public int[] finalPrices(int[] prices) {
        int[] arr=new int[prices.length];
        int ans=-1;
        for(int i=0;i<prices.length;i++){
            ans=-1;
            for(int j=i+1;j<prices.length;j++){
                if(prices[i]>=prices[j]){
                    ans=prices[i]-prices[j];
                    arr[i]=ans;
                    break;
                }
            }
            if(ans==-1) arr[i]=prices[i];
        }
        return arr;
    }
}