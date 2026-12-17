class RecentCounter {
    private final Queue<Integer> calls = new ArrayDeque<>();
    public int ping(int t) {
        calls.offer(t);
        while (calls.peek() < t - 3000) {
            calls.poll();
        }
        return calls.size();
    }
}