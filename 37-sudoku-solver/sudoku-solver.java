class Solution {
    public void solveSudoku(char[][] board) {
        solve(board, 0);
    }
    private boolean solve(char[][] board, int index) {
        if (index == 81) {
            return true;
        }
        int row = index / 9;
        int col = index % 9;
        if (board[row][col] != '.') {
            return solve(board, index + 1);
        }
        for (char digit = '1'; digit <= '9'; digit++) {
            if (valid(board, row, col, digit)) {
                board[row][col] = digit;
                if (solve(board, index + 1)) {
                    return true;
                }
                board[row][col] = '.';
            }
        }
        return false;
    }
    private boolean valid(char[][] board, int row, int col, char digit) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == digit || board[i][col] == digit) {
                return false;
            }
            if (board[row / 3 * 3 + i / 3][col / 3 * 3 + i % 3] == digit) {
                return false;
            }
        }
        return true;
    }
}