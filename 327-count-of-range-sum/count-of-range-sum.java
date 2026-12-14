class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        return count(prefix, 0, prefix.length, lower, upper);
    }
    private int count(long[] sums, int left, int right, int lower, int upper) {
        if (right - left <= 1) {
            return 0;
        }
        int mid = (left + right) / 2;
        int total = count(sums, left, mid, lower, upper) + count(sums, mid, right, lower, upper);
        int start = mid, end = mid;
        for (int i = left; i < mid; i++) {
            while (start < right && sums[start] - sums[i] < lower) {
                start++;
            }
            while (end < right && sums[end] - sums[i] <= upper) {
                end++;
            }
            total += end - start;
        }
        Arrays.sort(sums, left, right);
        return total;
    }
}