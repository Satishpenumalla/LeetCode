class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] distance = new int[n];
        int last = -n;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) last = i;
            distance[i] = i - last;
        }
        last = 2 * n;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) last = i;
            distance[i] = Math.min(distance[i], last - i);
        }
        return distance;
    }
}