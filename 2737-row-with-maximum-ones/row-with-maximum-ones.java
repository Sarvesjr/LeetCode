class Solution {
    public int[] rowAndMaximumOnes(int[][] nums){
        int m=nums.length, n=nums[0].length, max=0;
        int[] res = new int[2];
        for(int i=0; i<m; i++){
            int count=0;
            for(int j=0; j<n; j++){
                if(nums[i][j]==1) count++;
            }
            if(count>max){
                max=count;
                res[0]=i;
                res[1]=max;
            }
        }
        return res;
    }
}