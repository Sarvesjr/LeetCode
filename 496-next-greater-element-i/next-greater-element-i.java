class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] next = new int[10001];
        Arrays.fill(next, -1);
        int[] st = new int[nums2.length];
        int top = -1;
        for (int x : nums2) {
            while (top >= 0 && x > st[top]) {
                next[st[top--]] = x;
            }
            st[++top] = x;
        }

        for (int i = 0; i < nums1.length; i++) {
            nums1[i] = next[nums1[i]];
        }
        return nums1;
    }
}