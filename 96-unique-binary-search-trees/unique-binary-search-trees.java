class Solution {
    public int numTrees(int n) {
        int[] count = new int[n + 1];
        count[0] = 1;
        for (int size = 1; size <= n; size++) {
            for (int left = 0; left < size; left++) {
                int right = size - left - 1;
                count[size] += count[left] * count[right];
            }
        }
        return count[n];
    }
}