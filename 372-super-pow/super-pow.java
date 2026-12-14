class Solution {
    public int superPow(int a, int[] b) {
        int result = 1;
        for (int digit : b) {
            result = power(result, 10) * power(a, digit) % 1337;
        }
        return result;
    }
    private int power(int base, int exponent) {
        base %= 1337;
        int value = 1;
        for (int i = 0; i < exponent; i++) {
            value = value * base % 1337;
        }
        return value;
    }
}