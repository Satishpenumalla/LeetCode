class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] possible = new boolean[s.length() + 1];
        possible[0] = true;
        for (int i = 0; i < s.length(); i++) {
            if (possible[i]) {
                for (String word : wordDict) {
                    if (s.startsWith(word, i)) {
                        possible[i + word.length()] = true;
                    }
                }
            }
        }
        return possible[s.length()];
    }
}