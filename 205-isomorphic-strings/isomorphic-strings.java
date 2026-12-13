class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] first = new int[256];
        int[] second = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (first[a] != second[b]) {
                return false;
            }
            first[a] = i + 1;
            second[b] = i + 1;
        }
        return true;
    }
}