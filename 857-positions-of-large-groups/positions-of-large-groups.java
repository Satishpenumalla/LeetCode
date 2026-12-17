class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {
        List<List<Integer>> groups = new ArrayList<>();
        int start = 0;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(start)) continue;
            if (i - start >= 3) groups.add(Arrays.asList(start, i - 1));
            start = i;
        }
        return groups;
    }
}