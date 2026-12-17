class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int[][] rows = new int[mat.length][2];
        for (int i = 0; i < mat.length; i++) {
            rows[i][1] = i;
            for (int soldier : mat[i]) {
                if (soldier == 0) break;
                rows[i][0]++;
            }
        }
        Arrays.sort(rows, Comparator.comparingInt(row -> row[0]));
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = rows[i][1];
        }
        return result;
    }
}