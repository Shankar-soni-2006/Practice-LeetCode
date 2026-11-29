class Solution {
    int[][] dp;
    int helper(int st, int end, int[] nums) {
        if (st > end) return 0;
        if(dp[st][end] != -1) return dp[st][end];
        int max = 0;
        for (int i = st; i <= end; i++) {
            int l = (st - 1 < 0) ? 1 : nums[st - 1];
            int r = (end + 1 >= nums.length) ? 1 : nums[end + 1];
            int x = l * nums[i] * r;
            int c = x + helper(st, i - 1, nums) + helper(i + 1, end, nums);
            max = Math.max(max, c);
        }
        return dp[st][end] =  max;
    }
    public int maxCoins(int[] nums) {
        int n = nums.length;
        dp = new int[n][n];
        for(int[] x : dp) Arrays.fill(x, -1);
        return helper(0, nums.length - 1, nums);
    }
}
