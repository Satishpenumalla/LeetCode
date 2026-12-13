class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> indices = new ArrayList<>();
        Map<String, Integer> needed = new HashMap<>();
        for (String word : words) {
            needed.merge(word, 1, Integer::sum);
        }
        int width = words[0].length();
        for (int offset = 0; offset < width; offset++) {
            Map<String, Integer> window = new HashMap<>();
            int left = offset;
            for (int right = offset; right + width <= s.length(); right += width) {
                String word = s.substring(right, right + width);
                if (!needed.containsKey(word)) {
                    window.clear();
                    left = right + width;
                    continue;
                }
                window.merge(word, 1, Integer::sum);
                while (window.get(word) > needed.get(word)) {
                    String removed = s.substring(left, left + width);
                    window.merge(removed, -1, Integer::sum);
                    left += width;
                }
                if (right + width - left == words.length * width) {
                    indices.add(left);
                }
            }
        }
        return indices;
    }
}