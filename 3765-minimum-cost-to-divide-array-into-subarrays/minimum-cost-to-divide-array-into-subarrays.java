class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] sumNums = new long[n + 1];
        long[] sumCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            sumNums[i + 1] = sumNums[i] + nums[i];
            sumCost[i + 1] = sumCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            long extra = (long) k * (sumCost[n] - sumCost[i]);
            for (int j = i + 1; j <= n; j++) {
                long value = sumNums[j] * (sumCost[j] - sumCost[i]) + extra + dp[j];
                best = Math.min(best, value);
            }
            dp[i] = best;
        }
        return dp[0];
    }
}