class Solution {
    public int countGoodSubstrings(String str) {
        char[] s = str.toCharArray();
        int count=0;
        for(int i=0; i<=s.length-3; i++){
            if(s[i]!= s[i+1] && s[i]!=s[i+2] && s[i+1]!=s[i+2]) count++;
        }
        return count;
    }
}