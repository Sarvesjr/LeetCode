class Solution {
    public boolean find132pattern(int[] nums) {

        int n = nums.length;
        int[] a = new int[n];
        int top = -1;
        int third = Integer.MIN_VALUE;
        for(int i = n-1; i >= 0; i--) {
            if(nums[i] < third) return true;
            while(top != -1 && nums[i] > a[top]) {
                third = a[top];
                top--;
            }
            top++;
            a[top] = nums[i];
        }
        return false;
    }
}