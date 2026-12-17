class Solution {
    public int[] diStringMatch(String s) {
        int low = 0;
        int high = s.length();
        int[] result = new int[high + 1];
        for (int i = 0; i < s.length(); i++) {
            result[i] = s.charAt(i) == 'I' ? low++ : high--;
        }
        result[s.length()] = low;
        return result;
    }
}