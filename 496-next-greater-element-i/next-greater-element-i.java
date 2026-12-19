class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] next = new int[10001];
        Arrays.fill(next, -1);
        Stack<Integer> st = new Stack<>();

        for(int num:nums2){
            while(!st.isEmpty() && num>st.peek()) next[st.pop()]=num;
            st.push(num);
        }

        for(int i=0; i<nums1.length; i++){
            nums1[i]=next[nums1[i]];
        }
        return nums1;
    }
}