class Solution {
    public void gameOfLife(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int live = -board[r][c];
                for (int i = Math.max(0, r - 1); i <= Math.min(rows - 1, r + 1); i++) {
                    for (int j = Math.max(0, c - 1); j <= Math.min(cols - 1, c + 1); j++) {
                        live += board[i][j] & 1;
                    }
                }
                if (live == 3 || (live == 2 && board[r][c] == 1)) {
                    board[r][c] |= 2;
                }
            }
        }
        for (int[] row : board) {
            for (int i = 0; i < cols; i++) {
                row[i] >>= 1;
            }
        }
    }
}