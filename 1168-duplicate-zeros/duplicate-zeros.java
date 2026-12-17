class Solution {
    public void duplicateZeros(int[] arr) {
        int write = arr.length;
        for (int n : arr) {
            if (n == 0) write++;
        }
        for (int i = arr.length - 1; i >= 0; i--) {
            int value = arr[i];
            if (--write < arr.length) arr[write] = value;
            if (value == 0 && --write < arr.length) arr[write] = 0;
        }
    }
}