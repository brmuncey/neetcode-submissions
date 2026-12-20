class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length + 1];
        Arrays.fill(dp, -1);
        return Math.min(climb(cost, dp, 0), climb(cost, dp, 1));
    }

    private int climb(int[] cost, int[] dp, int i){
        if(i >= cost.length) return 0;
        if(dp[i] != -1) return dp[i];
        return dp[i] = cost[i] + Math.min(climb(cost, dp, i+1), climb(cost, dp, i+2));
    }
}
