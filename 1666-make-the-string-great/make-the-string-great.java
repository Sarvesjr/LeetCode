class Solution {
    public String makeGood(String s) {
        char[] arr = s.toCharArray();
        int top=0;

        for(int i=0; i<arr.length; i++){
            if(top>0 && Math.abs(arr[top-1]-arr[i])==32) top--;
            else{
                arr[top]=arr[i];
                top++;
            }
        }
        return new String(arr, 0, top);
    }
}