class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int i=0;
        int c=0;
        int add=0;
        for(int j=0;j<arr.length;j++){
            add+=arr[j];
            if(j-i+1==k){
                if(add/k>=threshold){
                    c++;
                }
                add-=arr[i];
                i++;
            }
        }
        return c;
    }
}