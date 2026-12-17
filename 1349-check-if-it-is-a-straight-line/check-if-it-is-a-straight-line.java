class Solution {
    public boolean checkStraightLine(int[][] coordinates) {
        int x = coordinates[0][0];
        int y = coordinates[0][1];
        int dx = coordinates[1][0] - x;
        int dy = coordinates[1][1] - y;
        for (int[] point : coordinates) {
            if ((point[0] - x) * dy != (point[1] - y) * dx) return false;
        }
        return true;
    }
}