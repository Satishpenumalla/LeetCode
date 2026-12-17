class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        boolean[] rows = new boolean[m];
        boolean[] cols = new boolean[n];
        for (int[] index : indices) {
            rows[index[0]] = !rows[index[0]];
            cols[index[1]] = !cols[index[1]];
        }
        int oddRows = 0;
        int oddCols = 0;
        for (boolean odd : rows) {
            if (odd) oddRows++;
        }
        for (boolean odd : cols) {
            if (odd) oddCols++;
        }
        return oddRows * (n - oddCols) + oddCols * (m - oddRows);
    }
}