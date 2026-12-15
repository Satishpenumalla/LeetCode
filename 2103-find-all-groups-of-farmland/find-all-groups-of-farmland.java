
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> groups = new ArrayList<>();

        int rows = land.length;
        int cols = land[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (land[i][j] == 0) continue;
                if (i > 0 && land[i - 1][j] == 1) continue;
                if (j > 0 && land[i][j - 1] == 1) continue;

                int bottom = i;
                int right = j;

                while (bottom + 1 < rows &&
                       land[bottom + 1][j] == 1) {
                    bottom++;
                }

                while (right + 1 < cols &&
                       land[i][right + 1] == 1) {
                    right++;
                }

                groups.add(new int[]{i, j, bottom, right});
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }
}
