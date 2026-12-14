class Solution {
    public boolean validUtf8(int[] data) {
        int remaining = 0;
        for (int value : data) {
            if (remaining > 0) {
                if ((value >> 6) != 2) {
                    return false;
                }
                remaining--;
            } else if (value < 128) {
                continue;
            } else if ((value >> 5) == 6) {
                remaining = 1;
            } else if ((value >> 4) == 14) {
                remaining = 2;
            } else if ((value >> 3) == 30) {
                remaining = 3;
            } else {
                return false;
            }
        }
        return remaining == 0;
    }
}