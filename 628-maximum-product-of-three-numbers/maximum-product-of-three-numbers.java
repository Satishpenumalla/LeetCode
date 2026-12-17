class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int largest = nums[n - 1];
        int lowPair = nums[0] * nums[1] * largest;
        int highPair = nums[n - 2] * nums[n - 3] * largest;
        return Math.max(lowPair, highPair);
    }
}