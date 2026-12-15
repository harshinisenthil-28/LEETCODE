class Solution {
    public int[] finalPrices(int[] prices) {
       Stack<Integer> st=new Stack<>();
       int[] arr=new int[prices.length];

       st.push(prices[prices.length-1]);
       arr[arr.length-1]=prices[prices.length-1];

       for(int i=arr.length-2;i>=0;i--){
                while(!st.isEmpty() && st.peek()>prices[i]){
                    st.pop();
                }
                if(st.isEmpty()){
                    st.push(prices[i]);
                    arr[i]=prices[i];
                }
                else{
                    arr[i]=prices[i]-st.peek();
                    st.push(prices[i]);
                }
       }
       return arr;
    }
}