class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int right = 1;
        int maxprofit=0;

        while (right<prices.length){
            int curr = prices[right]-prices[left];
            if(prices[left]<prices[right]){
                maxprofit=Math.max(curr, maxprofit);
            }
            else{
                left = right;
            }
            right+=1;
        }
        return maxprofit;
    }
}