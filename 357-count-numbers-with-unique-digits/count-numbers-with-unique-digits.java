class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        int count = 1;
        int ways = 9;
        for (int length = 1; length <= Math.min(n, 10); length++) {
            count += ways;
            ways *= 10 - length;
        }
        return count;
    }
}