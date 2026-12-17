class Solution {
    public int distanceBetweenBusStops(int[] distance, int start, int destination) {
        int total = 0;
        int direct = 0;
        int low = Math.min(start, destination);
        int high = Math.max(start, destination);
        for (int i = 0; i < distance.length; i++) {
            total += distance[i];
            if (i >= low && i < high) direct += distance[i];
        }
        return Math.min(direct, total - direct);
    }
}