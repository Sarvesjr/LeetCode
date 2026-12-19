class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for(int rows=1; rows<m; rows++){
            for(int cols=1; cols<n; cols++){
                dp[cols]=dp[cols]+dp[cols-1];
            }
        }
        return dp[n-1];
    }
}