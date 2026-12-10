class Solution {
    public int maxArea(int[] height) {
        int l=0, r=height.length-1, maxWater=0;
        while(l<r){
            int w = r-l;
            int h = Math.min(height[l], height[r]);
            int a = w*h;
            maxWater = Math.max(maxWater, a);
            if(height[l]<height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return maxWater;
    }
}