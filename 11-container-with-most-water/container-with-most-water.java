class Solution {
    public int maxArea(int[] height) {
        int l=0, r=height.length-1, max=0;
        while(l<r){
            int h = Math.min(height[r],height[l]);
            max = Math.max((r-l) *h, max);
            while (l < r && height[l] <= h) l++;
            while (l < r && height[r] <= h) r--;
        }
        return max;
    }
}