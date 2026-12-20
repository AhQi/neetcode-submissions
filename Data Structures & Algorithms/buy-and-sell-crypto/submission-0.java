class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int curMin = Integer.MAX_VALUE;

        for (int price : prices) {
            profit = Math.max(profit, price - curMin);

            curMin = Math.min(curMin, price);
        }

        return profit;
        
    }
}
