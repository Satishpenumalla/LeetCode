class Solution {
    public void solve(char[][] board) {
        int rows = board.length;
        int cols = board[0].length;
        for (int i = 0; i < rows; i++) {
            mark(board, i, 0);
            mark(board, i, cols - 1);
        }
        for (int j = 0; j < cols; j++) {
            mark(board, 0, j);
            mark(board, rows - 1, j);
        }
        for (char[] row : board) {
            for (int j = 0; j < cols; j++) {
                row[j] = row[j] == '#' ? 'O' : 'X';
            }
        }
    }
    private void mark(char[][] board, int r, int c) {
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length || board[r][c] != 'O') {
            return;
        }
        board[r][c] = '#';
        mark(board, r + 1, c);
        mark(board, r - 1, c);
        mark(board, r, c + 1);
        mark(board, r, c - 1);
    }
}