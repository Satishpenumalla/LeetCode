class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        Map<String, Integer> indices = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            indices.put(new StringBuilder(words[i]).reverse().toString(), i);
        }
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int j = 0; j <= word.length(); j++) {
                if (palindrome(word, 0, j - 1)) {
                    Integer other = indices.get(word.substring(j));
                    if (other != null && other != i) {
                        result.add(List.of(other, i));
                    }
                }
                if (j < word.length() && palindrome(word, j, word.length() - 1)) {
                    Integer other = indices.get(word.substring(0, j));
                    if (other != null && other != i) {
                        result.add(List.of(i, other));
                    }
                }
            }
        }
        return result;
    }
    private boolean palindrome(String word, int left, int right) {
        while (left < right) {
            if (word.charAt(left++) != word.charAt(right--)) {
                return false;
            }
        }
        return true;
    }
}