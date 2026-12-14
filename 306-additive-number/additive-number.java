class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();
        for (int i = 1; i <= n / 2; i++) {
            if (i > 1 && num.charAt(0) == '0') {
                break;
            }
            for (int j = i + 1; j < n && n - j >= Math.max(i, j - i); j++) {
                if (j > i + 1 && num.charAt(i) == '0') {
                    break;
                }
                long a = Long.parseLong(num.substring(0, i));
                long b = Long.parseLong(num.substring(i, j));
                int index = j;
                while (index < n) {
                    long sum = a + b;
                    String digits = Long.toString(sum);
                    if (!num.startsWith(digits, index)) {
                        break;
                    }
                    index += digits.length();
                    a = b;
                    b = sum;
                }
                if (index == n) {
                    return true;
                }
            }
        }
        return false;
    }
}