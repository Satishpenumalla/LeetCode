class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        choose(1, n, k, new ArrayList<>(), result);
        return result;
    }
    private void choose(int start, int n, int k, List<Integer> path, List<List<Integer>> result) {
        if (k == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i <= n - k + 1; i++) {
            path.add(i);
            choose(i + 1, n, k - 1, path, result);
            path.remove(path.size() - 1);
        }
    }
}