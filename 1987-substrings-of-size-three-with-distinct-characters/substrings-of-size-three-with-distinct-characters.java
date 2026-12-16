class Solution {
    public int countGoodSubstrings(String str) {
        int n = str.length(), count=0;
        if(n<3) return 0;
        for(int i=0; i<=n-3; i++){
            char a = str.charAt(i), b = str.charAt(i+1), c = str.charAt(i+2);
            if(a!=b && b!=c && a!=c) count++;
        }
        return count;
    }
}