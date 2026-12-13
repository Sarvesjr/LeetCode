class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int l=0, r=m*n-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            int i=mid/n, j=mid%n;

            if(target==matrix[i][j]) return true;
            else if(target<matrix[i][j]) r = mid-1;
            else l = mid+1;
        }
        return false;
    }
}