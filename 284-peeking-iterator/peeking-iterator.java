class PeekingIterator implements Iterator<Integer> {
    private final Iterator<Integer> source;
    private Integer current;
    public PeekingIterator(Iterator<Integer> iterator) {
        source = iterator;
        advance();
    }
    private void advance() {
        current = source.hasNext() ? source.next() : null;
    }
    public Integer peek() {
        return current;
    }
    public Integer next() {
        Integer value = current;
        advance();
        return value;
    }
    public boolean hasNext() {
        return current != null;
    }
}