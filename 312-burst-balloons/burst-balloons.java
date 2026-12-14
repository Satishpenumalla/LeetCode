class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length + 2;
        int[] values = new int[n];
        values[0] = values[n - 1] = 1;
        System.arraycopy(nums, 0, values, 1, nums.length);
        int[][] best = new int[n][n];
        for (int gap = 2; gap < n; gap++) {
            for (int left = 0; left + gap < n; left++) {
                int right = left + gap;
                for (int last = left + 1; last < right; last++) {
                    int coins = values[left] * values[last] * values[right];
                    coins += best[left][last] + best[last][right];
                    best[left][right] = Math.max(best[left][right], coins);
                }
            }
        }
        return best[0][n - 1];
    }
}