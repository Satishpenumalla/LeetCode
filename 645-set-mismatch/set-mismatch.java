class Solution {
    public int[] findErrorNums(int[] nums) {
        boolean[] seen = new boolean[nums.length + 1];
        int duplicate = 0;
        int missing = 0;
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];
            if (seen[value]) duplicate = value;
            seen[value] = true;
            missing += i + 1 - value;
        }
        return new int[]{duplicate, missing + duplicate};
    }
}