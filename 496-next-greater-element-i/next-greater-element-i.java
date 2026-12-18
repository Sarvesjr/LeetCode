class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2){
        int[] res = new int[nums1.length];
        int[] next = new int[10001];
        Stack<Integer> st = new Stack<>();
        for(int x : nums2){
            while(!st.isEmpty() && x>st.peek()) next[st.pop()]=x;
            st.push(x);
        }
        for(int i=0; i<nums1.length; i++){
            int val = next[nums1[i]];
            if(val==0) res[i]=-1;
            else res[i]=val;
        }
        return res;
    }
}