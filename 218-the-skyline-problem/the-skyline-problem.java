class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> events = new ArrayList<>();
        for (int[] building : buildings) {
            events.add(new int[]{building[0], -building[2]});
            events.add(new int[]{building[1], building[2]});
        }
        events.sort(Comparator.comparingInt(event -> event[0]));
        TreeMap<Integer, Integer> active = new TreeMap<>();
        active.put(0, 1);
        List<List<Integer>> result = new ArrayList<>();
        int previous = 0;
        int i = 0;
        while (i < events.size()) {
            int x = events.get(i)[0];
            while (i < events.size() && events.get(i)[0] == x) {
                int height = events.get(i++)[1];
                if (height < 0) {
                    active.merge(-height, 1, Integer::sum);
                } else if (active.merge(height, -1, Integer::sum) == 0) {
                    active.remove(height);
                }
            }
            int current = active.lastKey();
            if (previous != current) {
                result.add(Arrays.asList(x, current));
                previous = current;
            }
        }
        return result;
    }
}