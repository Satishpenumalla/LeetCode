class Solution {
    public int totalNQueens(int n) {
        return count(new int[n], 0);
    }
    private int count(int[] cols, int row) {
        int n = cols.length;
        if (row == n) {
            return 1;
        }
        int ways = 0;
        for (int col = 0; col < n; col++) {
            boolean safe = true;
            for (int r = 0; r < row; r++) {
                if (cols[r] == col || Math.abs(cols[r] - col) == row - r) {
                    safe = false;
                    break;
                }
            }
            if (safe) {
                cols[row] = col;
                ways += count(cols, row + 1);
            }
        }
        return ways;
    }
}