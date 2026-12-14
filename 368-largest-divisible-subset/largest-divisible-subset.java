class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        Arrays.sort(nums);
        int[] length = new int[nums.length];
        int[] previous = new int[nums.length];
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            length[i] = 1;
            previous[i] = -1;
            for (int j = 0; j < i; j++) {
                if (nums[i] % nums[j] == 0 && length[j] + 1 > length[i]) {
                    length[i] = length[j] + 1;
                    previous[i] = j;
                }
            }
            if (length[i] > length[best]) {
                best = i;
            }
        }
        List<Integer> result = new ArrayList<>();
        while (best != -1) {
            result.add(nums[best]);
            best = previous[best];
        }
        return result;
    }
}