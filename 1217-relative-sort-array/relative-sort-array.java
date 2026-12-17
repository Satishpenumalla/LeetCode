class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] counts = new int[1001];
        for (int value : arr1) {
            counts[value]++;
        }
        int index = 0;
        for (int value : arr2) {
            while (counts[value] > 0) {
                arr1[index++] = value;
                counts[value]--;
            }
        }
        for (int value = 0; value < counts.length; value++) {
            while (counts[value] > 0) {
                arr1[index++] = value;
                counts[value]--;
            }
        }
        return arr1;
    }
}