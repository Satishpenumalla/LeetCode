class Solution {
    public boolean isLongPressedName(String name, String typed) {
        int index = 0;
        for (int i = 0; i < typed.length(); i++) {
            char c = typed.charAt(i);
            if (index < name.length() && name.charAt(index) == c) {
                index++;
            } else if (i == 0 || typed.charAt(i - 1) != c) {
                return false;
            }
        }
        return index == name.length();
    }
}