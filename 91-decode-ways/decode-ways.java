class Solution {
    public int numDecodings(String s) {
        int previous = 1;
        int current = s.charAt(0) == '0' ? 0 : 1;
        for (int i = 1; i < s.length(); i++) {
            int ways = s.charAt(i) == '0' ? 0 : current;
            int pair = Integer.parseInt(s.substring(i - 1, i + 1));
            if (pair >= 10 && pair <= 26) {
                ways += previous;
            }
            previous = current;
            current = ways;
        }
        return current;
    }
}