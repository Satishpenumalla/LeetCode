class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] available = new int[26];
        for (char c : chars.toCharArray()) {
            available[c - 'a']++;
        }
        int total = 0;
        for (String word : words) {
            int[] remaining = available.clone();
            boolean valid = true;
            for (char c : word.toCharArray()) {
                if (--remaining[c - 'a'] < 0) {
                    valid = false;
                    break;
                }
            }
            if (valid) total += word.length();
        }
        return total;
    }
}