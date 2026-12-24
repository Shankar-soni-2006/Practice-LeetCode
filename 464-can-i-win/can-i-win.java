class Solution{
    int [][] dp;
	public int helper(int sum, int pl, int msk, int target, int limit){
		if(dp[pl][msk] != -1) return dp[pl][msk];
		else{
			for (int i = 1; i <= limit; i++) {
				if(((1<<(i-1)) & msk) ==0){
					if(sum+i>=target || helper(sum+i, 1-pl, msk | (1<<(i-1)), target, limit) != 1)
						return dp[pl][msk] = 1;
				}
			}
		}
		return dp[pl][msk] = 0;
	}
	public boolean canIWin(int max, int des) {
		if(max * (max + 1) / 2 < des) return false;
		dp = new int[2][1<<21];
		for (int [] x:dp) {
			Arrays.fill(x, -1);
		}
		return helper(0, 0, 0, des, max) == 1;
	}
}