class Solution {
    public String kthDistinct(String[] arr, int k) {
        int num=0;
        String s="";
        for(int i=0;i<arr.length;i++){
            num=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j])){
                    num++;
                }
            }
            if(num==1){
                k--;
                if(k==0){
                    s=arr[i];
                    break;
                }
            }
        }
        return s;
    }
}
