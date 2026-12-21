class Solution {
    private int N=26;
    public boolean closeStrings(String word1, String word2) {
        //count the letters
        int[] arr1 = new int[N], arr2 = new int[N];
        for(char ch : word1.toCharArray()) arr1[ch-'a']++;
        for(char ch : word2.toCharArray()) arr2[ch-'a']++;

        //if one has a letter which another doesn't or doesn't exist skip
        for(int i=0; i<N; i++){
            if(arr1[i]==arr2[i]) continue;
            if(arr1[i]==0 || arr2[i]==0) return false;
        }
        //sort the arrays and check
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        for(int i=0; i<N; i++){
            if(arr1[i]!=arr2[i]) return false;
        }
        return true;
    }
}