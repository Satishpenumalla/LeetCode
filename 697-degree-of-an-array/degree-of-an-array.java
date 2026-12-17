class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> first = new HashMap<>();
        Map<Integer, Integer> counts = new HashMap<>();
        int degree = 0;
        int best = nums.length;
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];
            first.putIfAbsent(value, i);
            int count = counts.merge(value, 1, Integer::sum);
            int length = i - first.get(value) + 1;
            if (count > degree) {
                degree = count;
                best = length;
            } else if (count == degree) {
                best = Math.min(best, length);
            }
        }
        return best;
    }
}