class RandomizedCollection {
    private final List<Integer> values = new ArrayList<>();
    private final Map<Integer, Set<Integer>> positions = new HashMap<>();
    private final Random random = new Random();
    public RandomizedCollection() {
    }
    public boolean insert(int val) {
        Set<Integer> indices = positions.computeIfAbsent(val, key -> new LinkedHashSet<>());
        indices.add(values.size());
        values.add(val);
        return indices.size() == 1;
    }
    public boolean remove(int val) {
        Set<Integer> indices = positions.get(val);
        if (indices == null) {
            return false;
        }
        int index = indices.iterator().next();
        int end = values.size() - 1;
        int last = values.get(end);
        indices.remove(index);
        if (index != end) {
            values.set(index, last);
            positions.get(last).remove(end);
            positions.get(last).add(index);
        }
        values.remove(end);
        if (indices.isEmpty()) {
            positions.remove(val);
        }
        return true;
    }
    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}