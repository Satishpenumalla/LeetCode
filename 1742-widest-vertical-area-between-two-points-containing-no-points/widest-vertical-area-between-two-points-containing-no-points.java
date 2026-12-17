class Solution {
    public int maxWidthOfVerticalArea(int[][] points) {
        Arrays.sort(points, Comparator.comparingInt(point -> point[0]));
        int widest = 0;
        for (int i = 1; i < points.length; i++) {
            widest = Math.max(widest, points[i][0] - points[i - 1][0]);
        }
        return widest;
    }
}