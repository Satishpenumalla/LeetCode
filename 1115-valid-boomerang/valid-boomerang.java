class Solution {
    public boolean isBoomerang(int[][] points) {
        int[] a = points[0];
        int[] b = points[1];
        int[] c = points[2];
        int left = (b[0] - a[0]) * (c[1] - a[1]);
        int right = (b[1] - a[1]) * (c[0] - a[0]);
        return left != right;
    }
}