class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];
        for (int i = 0; i < order.length(); i++) {
            rank[order.charAt(i) - 'a'] = i;
        }
        for (int i = 1; i < words.length; i++) {
            String a = words[i - 1];
            String b = words[i];
            int j = 0;
            int limit = Math.min(a.length(), b.length());
            while (j < limit && a.charAt(j) == b.charAt(j)) {
                j++;
            }
            if (j == limit) {
                if (a.length() > b.length()) return false;
            } else if (rank[a.charAt(j) - 'a'] > rank[b.charAt(j) - 'a']) {
                return false;
            }
        }
        return true;
    }
}