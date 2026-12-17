class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] required = counts(licensePlate);
        String best = null;
        for (String word : words) {
            if (best != null && word.length() >= best.length()) continue;
            int[] available = counts(word);
            boolean valid = true;
            for (int i = 0; i < 26; i++) {
                if (available[i] < required[i]) {
                    valid = false;
                    break;
                }
            }
            if (valid) best = word;
        }
        return best;
    }
    private int[] counts(String text) {
        int[] count = new int[26];
        for (char c : text.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') count[c - 'a']++;
        }
        return count;
    }
}