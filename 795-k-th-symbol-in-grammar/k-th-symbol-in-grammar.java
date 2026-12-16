class Solution {
    public int kthGrammar(int n, int k) {
        boolean same = true;
        int len = 1 << (n - 1);

        while (len > 1) {
            len >>= 1;
            if (k > len) {
                k -= len;
                same = !same;
            }
        }
        return same ? 0 : 1;
    }
}