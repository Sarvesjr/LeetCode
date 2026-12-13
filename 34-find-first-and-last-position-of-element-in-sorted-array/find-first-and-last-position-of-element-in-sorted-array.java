class Solution {
    public int[] searchRange(int[] nums, int target) {
        return new int[]{findFirst(nums, target),findLast(nums, target)};
    }
    private int findFirst(int[] nums, int target){
        int l=0, r=nums.length-1, ans=-1;
        while(l<=r){
            int m = l+(r-l)/2;
            if(nums[m]==target){
                ans = m;
                r=m-1; //search left for first occurence
            }
            else if(target<nums[m]) r=m-1;
            else l=m+1;
        }
        return ans;
    }
    private int findLast(int[] nums, int target){
        int l=0, r=nums.length-1, ans=-1;
        while(l<=r){
            int m = l+(r-l)/2;
            if(nums[m]==target){
                ans = m;
                l=m+1; //search right for last occurence
            }
            else if(target<nums[m]) r=m-1;
            else l=m+1;
        }
        return ans;
    }
}