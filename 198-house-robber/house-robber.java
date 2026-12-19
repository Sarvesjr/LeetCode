class Solution {
    public int rob(int[] nums) {
        int p=0, q=0;
        for(int num:nums){
            int curr = Math.max(p, q+num);
            q=p;
            p=curr;
        }
        return p;
    }
}