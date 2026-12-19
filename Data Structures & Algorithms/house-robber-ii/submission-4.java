class Solution {
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        int[] dp1 = new int[nums.length];
        int[] dp2 = new int[nums.length];
        //Arrays.fill(dp1, -1);
        //Arrays.fill(dp2, -1);
        return Math.max(rob(nums, dp1, 0, nums.length - 2), rob(nums, dp2, 1, nums.length - 1));
    }

    private int rob(int[] nums, int[] dp, int i, int end){
        if(i > end) return 0;
        if(dp[i] != 0) return dp[i];
        return dp[i] = Math.max(rob(nums, dp, i + 1, end), nums[i] + rob(nums, dp, i + 2, end));
    }
}