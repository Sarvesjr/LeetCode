class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k=k%n;
        int[] prev = new int[n-k];
        int[] after = new int[k];

        for(int i=0; i<n-k; i++){
            prev[i]=nums[i];
        }

        for(int i=0; i<k; i++){
            after[i]=nums[n-k+i];
        }

        for(int i=0; i<k; i++){
            nums[i]=after[i];
        }
        for(int i=0; i<n-k; i++){
            nums[k+i]= prev[i];
        }
    }
}