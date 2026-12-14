class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] best = new int[k];
        for (int size = Math.max(0, k - nums2.length); size <= Math.min(k, nums1.length); size++) {
            int[] a = pick(nums1, size);
            int[] b = pick(nums2, k - size);
            int[] merged = new int[k];
            int i = 0, j = 0;
            for (int pos = 0; pos < k; pos++) {
                merged[pos] = greater(a, i, b, j) ? a[i++] : b[j++];
            }
            if (greater(merged, 0, best, 0)) {
                best = merged;
            }
        }
        return best;
    }
    private int[] pick(int[] nums, int size) {
        int[] result = new int[size];
        int length = 0;
        for (int i = 0; i < nums.length; i++) {
            while (length > 0 && result[length - 1] < nums[i] && length + nums.length - i > size) {
                length--;
            }
            if (length < size) {
                result[length++] = nums[i];
            }
        }
        return result;
    }
    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        return j == b.length || (i < a.length && a[i] > b[j]);
    }
}