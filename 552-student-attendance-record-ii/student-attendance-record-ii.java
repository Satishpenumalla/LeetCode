class Solution {
    public int checkRecord(int n) {
        int mod = 1000000007;
        long[] dp = {1, 0, 0, 0, 0, 0};
        for (int day = 0; day < n; day++) {
            long noAbsence = (dp[0] + dp[1] + dp[2]) % mod;
            long oneAbsence = (dp[3] + dp[4] + dp[5] + noAbsence) % mod;
            dp = new long[]{noAbsence, dp[0], dp[1], oneAbsence, dp[3], dp[4]};
        }
        return (int) (Arrays.stream(dp).sum() % mod);
    }
}