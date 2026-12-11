class Solution {
    public String removeDuplicates(String s) {
        StringBuilder st = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            int len = st.length();
            if(len>0 && st.charAt(len-1)==c){
                st.deleteCharAt(len-1);
            } else{
                st.append(c);
            }
        }
        return st.toString();    
    }
}