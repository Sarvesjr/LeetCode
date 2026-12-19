class Solution {
    public int numIslands(char[][] g) {
        int count=0;
        for(int i=0; i<g.length; i++){
            for(int j=0; j<g[0].length; j++){
                count+=sink(g,i,j);
            }
        }
        return count;
    }
    int sink(char[][] g, int i, int j){
        if(i<0||i==g.length||j<0||j==g[0].length||g[i][j]=='0') return 0;
        g[i][j]='0';
        sink(g, i+1,j);
        sink(g, i-1, j);
        sink(g, i, j+1);
        sink(g, i, j-1);
        return 1;
    }
}