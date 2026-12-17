class Solution {
    public String removeDuplicates(String s) {
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            int last = result.length() - 1;
            if (last >= 0 && result.charAt(last) == c) {
                result.setLength(last);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}