class Solution {
    public int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);

        /*int n = haystack.length(), m = needle.length();
        for(int start=0; start<=n-m; start++){
            int i=start, j=0;
            while(j<m && haystack.charAt(i)==needle.charAt(j)){
                i++;
                j++;
            }
            if(j==m) return start;
        }
        return -1;*/
    }
}