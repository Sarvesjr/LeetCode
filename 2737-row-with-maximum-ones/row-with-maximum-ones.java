class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int row=mat.length, col=mat[0].length, max=0, maxRow=0;
        for(int i=0;i<row;i++){
           int count=0;
           for(int j=0;j<col;j++){ 
               count+=mat[i][j];
            }
            if(count>max){
               max=count;
               maxRow=i;
            }
        }
        return new int[]{maxRow,max};
    }
}