class Solution {
    public boolean isNumber(String s) {
        boolean digit = false;
        boolean dot = false;
        boolean exponent = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                digit = true;
            } else if (c == '.' && !dot && !exponent) {
                dot = true;
            } else if ((c == 'e' || c == 'E') && digit && !exponent) {
                exponent = true;
                digit = false;
            } else if (c == '+' || c == '-') {
                if (i > 0 && Character.toLowerCase(s.charAt(i - 1)) != 'e') {
                    return false;
                }
            } else {
                return false;
            }
        }
        return digit;
    }
}