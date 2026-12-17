class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] squares = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        for (int i = right; i >= 0; i--) {
            int value = -nums[left] > nums[right] ? nums[left++] : nums[right--];
            squares[i] = value * value;
        }
        return squares;
    }
}