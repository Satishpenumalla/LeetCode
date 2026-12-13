class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        long remaining = Math.abs((long) dividend);
        long step = Math.abs((long) divisor);
        long quotient = 0;
        for (int bit = 31; bit >= 0; bit--) {
            if ((step << bit) <= remaining) {
                remaining -= step << bit;
                quotient += 1L << bit;
            }
        }
        boolean negative = (dividend < 0) != (divisor < 0);
        return (int) (negative ? -quotient : quotient);
    }
}