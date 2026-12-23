class Solution {
    public int equalPairs(int[][] grid) {
        int r = grid.length, c = grid[0].length;
        int count = 0;
        for (int i=0;i<r;++i) {
            for (int j=0;j<c;++j) {
                if (check(i, j, grid)) count++;
            }
        }
        return count;

    }
    boolean check(int r, int c, int[][] grid) {
        for (int i=0;i<grid.length;++i) {
            if (grid[r][i] != grid[i][c]) return false;
        }
        return true;
    }
}