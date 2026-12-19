class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] next = new int[10001];
        Arrays.fill(next, -1); // shortcut: no need to check for 0 later
        
        Stack<Integer> st = new Stack<>();
        for (int x : nums2) {
            while (!st.isEmpty() && x > st.peek()) {
                next[st.pop()] = x;
            }
            st.push(x);
        }
        
        for (int i = 0; i < nums1.length; i++) {
            nums1[i] = next[nums1[i]]; // reuse nums1 directly (saves creating res[])
        }
        return nums1;
    }
}