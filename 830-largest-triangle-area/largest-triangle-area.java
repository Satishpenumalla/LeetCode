class Solution {
    public double largestTriangleArea(int[][] points) {
        int best = 0;
        for (int i = 0; i < points.length; i++) {
            int[] a = points[i];
            for (int j = i + 1; j < points.length; j++) {
                int[] b = points[j];
                for (int k = j + 1; k < points.length; k++) {
                    int[] c = points[k];
                    int cross = (b[0] - a[0]) * (c[1] - a[1]) - (b[1] - a[1]) * (c[0] - a[0]);
                    best = Math.max(best, Math.abs(cross));
                }
            }
        }
        return best / 2.0;
    }
}