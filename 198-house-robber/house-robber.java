class Solution {
    public int rob(int[] nums) {
        int p1=0, p2=0;
        for(int m:nums){
            int curr = Math.max(p1, p2+m);
            p2=p1;
            p1=curr;
        }
        return p1;
    }
}