class Solution {
    public int maxProfit(int[] prices) {
        int profit=0, min=Integer.MAX_VALUE;
        for(int p : prices){
            if(min > p) min = p;
            profit = Math.max(profit, p - min);
        }
        return profit;
    }
}
