class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] arr=s.split("\\s+");
        int left=0;
        int right=arr.length-1;
        while(left<right){
            String temp=arr[right];
            arr[right]=arr[left];
            arr[left]=temp;
            left++;
            right--;
        }
        String ans="";
        for(int i=0;i<arr.length;i++){
            if(i<arr.length-1){
                ans+=arr[i];
                ans+=" ";
            }
            else{
                ans+=arr[i];
            }
        }
        return ans;
    }
}