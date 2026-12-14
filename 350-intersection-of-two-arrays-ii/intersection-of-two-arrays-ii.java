class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums1) {
            counts.merge(num, 1, Integer::sum);
        }
        int[] result = new int[Math.min(nums1.length, nums2.length)];
        int size = 0;
        for (int num : nums2) {
            int remaining = counts.getOrDefault(num, 0);
            if (remaining > 0) {
                result[size++] = num;
                counts.put(num, remaining - 1);
            }
        }
        return Arrays.copyOf(result, size);
    }
}