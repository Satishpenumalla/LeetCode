class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int[] tree = new int[20002];
        Integer[] result = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int index = nums[i] + 10001;
            int count = 0;
            for (int j = index - 1; j > 0; j -= j & -j) {
                count += tree[j];
            }
            result[i] = count;
            for (int j = index; j < tree.length; j += j & -j) {
                tree[j]++;
            }
        }
        return Arrays.asList(result);
    }
}