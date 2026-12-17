class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int sum = 0;
        int min = Integer.MAX_VALUE;
        for (int n : nums) {
            if (n < 0 && k > 0) {
                n = -n;
                k--;
            }
            min = Math.min(min, n);
            sum += n;
        }
        return k % 2 == 0 ? sum : sum - 2 * min;
    }
}