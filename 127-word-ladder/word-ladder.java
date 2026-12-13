class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> unused = new HashSet<>(wordList);
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(beginWord);
        unused.remove(beginWord);
        int distance = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                char[] letters = word.toCharArray();
                for (int j = 0; j < letters.length; j++) {
                    char original = letters[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        letters[j] = c;
                        String next = new String(letters);
                        if (unused.remove(next)) {
                            if (next.equals(endWord)) {
                                return distance + 1;
                            }
                            queue.offer(next);
                        }
                    }
                    letters[j] = original;
                }
            }
            distance++;
        }
        return 0;
    }
}