class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> pairs = new ArrayList<>();
        int best = Integer.MAX_VALUE;
        for (int i = 1; i < arr.length; i++) {
            int diff = arr[i] - arr[i - 1];
            if (diff < best) {
                best = diff;
                pairs.clear();
            }
            if (diff == best) pairs.add(Arrays.asList(arr[i - 1], arr[i]));
        }
        return pairs;
    }
}