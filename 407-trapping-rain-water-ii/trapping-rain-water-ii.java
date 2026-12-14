class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length;
        int n = heightMap[0].length;
        PriorityQueue<int[]> border = new PriorityQueue<>(Comparator.comparingInt(cell -> cell[2]));
        boolean[][] seen = new boolean[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (r == 0 || c == 0 || r == m - 1 || c == n - 1) {
                    border.offer(new int[]{r, c, heightMap[r][c]});
                    seen[r][c] = true;
                }
            }
        }
        int water = 0;
        int[] directions = {1, 0, -1, 0, 1};
        while (!border.isEmpty()) {
            int[] cell = border.poll();
            for (int i = 0; i < 4; i++) {
                int r = cell[0] + directions[i];
                int c = cell[1] + directions[i + 1];
                if (r < 0 || c < 0 || r >= m || c >= n || seen[r][c]) {
                    continue;
                }
                seen[r][c] = true;
                int height = heightMap[r][c];
                water += Math.max(0, cell[2] - height);
                border.offer(new int[]{r, c, Math.max(height, cell[2])});
            }
        }
        return water;
    }
}