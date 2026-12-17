class Solution {
    public int projectionArea(int[][] grid) {
        int area = 0;
        for (int i = 0; i < grid.length; i++) {
            int row = 0;
            int column = 0;
            for (int j = 0; j < grid.length; j++) {
                if (grid[i][j] > 0) area++;
                row = Math.max(row, grid[i][j]);
                column = Math.max(column, grid[j][i]);
            }
            area += row + column;
        }
        return area;
    }
}