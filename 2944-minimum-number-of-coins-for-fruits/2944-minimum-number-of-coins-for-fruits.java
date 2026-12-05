class Solution {
    public int minimumCoins(int[] prices) {
        int n = prices.length;
        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int maxReach = Math.min(n, 2 * i + 2);
            int minNext = Integer.MAX_VALUE;
            for (int j = i + 1; j <= maxReach; j++) {
                minNext = Math.min(minNext, dp[j]);
            }
            dp[i] = prices[i] + minNext;
        }
        return dp[0];
    }
}