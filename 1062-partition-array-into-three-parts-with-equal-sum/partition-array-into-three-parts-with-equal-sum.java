class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int total = 0;
        for (int value : arr) {
            total += value;
        }
        if (total % 3 != 0) return false;
        int sum = 0;
        int parts = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            sum += arr[i];
            if (sum == total / 3) {
                parts++;
                sum = 0;
                if (parts == 2) return true;
            }
        }
        return false;
    }
}