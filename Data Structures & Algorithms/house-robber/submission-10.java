class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n + 1];
        //Arrays.fill(dp, -1);
        return rob(nums, dp, 0);
    }

    private int rob(int[] nums, int[] dp, int i){
        if(i >= nums.length) return 0;
        if(dp[i] != 0) return dp[i];
        return dp[i] = Math.max(rob(nums, dp, i + 1), nums[i] + rob(nums, dp, i+2));
    }
}
