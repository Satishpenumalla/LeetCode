class Solution {
    public boolean canCross(int[] stones) {
        Map<Integer, Set<Integer>> jumps = new HashMap<>();
        for (int stone : stones) {
            jumps.put(stone, new HashSet<>());
        }
        jumps.get(0).add(0);
        for (int stone : stones) {
            for (int previous : jumps.get(stone)) {
                for (int step = previous - 1; step <= previous + 1; step++) {
                    if (step > 0 && jumps.containsKey(stone + step)) {
                        jumps.get(stone + step).add(step);
                    }
                }
            }
        }
        return !jumps.get(stones[stones.length - 1]).isEmpty();
    }
}