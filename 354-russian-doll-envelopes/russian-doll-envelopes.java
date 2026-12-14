class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
        int[] tails = new int[envelopes.length];
        int size = 0;
        for (int[] envelope : envelopes) {
            int index = Arrays.binarySearch(tails, 0, size, envelope[1]);
            if (index < 0) {
                index = -index - 1;
            }
            tails[index] = envelope[1];
            if (index == size) {
                size++;
            }
        }
        return size;
    }
}