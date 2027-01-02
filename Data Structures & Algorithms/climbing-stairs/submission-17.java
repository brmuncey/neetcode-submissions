class Solution {
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        return climb(n, dp);
    }

    private int climb(int i, int[] dp){
        if(i == 0 || i == 1) return 1;
        if(dp[i] != 0) return dp[i];
        return dp[i] = climb(i-1, dp) + climb(i-2, dp);
    }
}
