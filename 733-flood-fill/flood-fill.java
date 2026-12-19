class Solution {
    int[][] d = {{1,0}, {-1,0}, {0,1}, {0,-1}};
    public int[][] floodFill(int[][] g, int r, int c, int k) {
        int old=g[r][c];
        if(old!=k) dfs(g,r,c,old,k);
        return g;
    }
    void dfs(int[][] g, int r, int c, int old, int k){
        if(r<0||c<0||r==g.length||c==g[0].length|| g[r][c]!=old) return;
        g[r][c]=k;
        for(int[] x:d) dfs(g, r+x[0], c+x[1], old, k);
    }
}