class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> lines = new ArrayList<>();
        int start = 0;
        while (start < words.length) {
            int end = start;
            int letters = 0;
            while (end < words.length && letters + words[end].length() + end - start <= maxWidth) {
                letters += words[end].length();
                end++;
            }
            int gaps = end - start - 1;
            int spaces = maxWidth - letters;
            boolean leftAlign = end == words.length || gaps == 0;
            StringBuilder line = new StringBuilder(words[start]);
            for (int i = 0; i < gaps; i++) {
                int padding = leftAlign ? 1 : spaces / gaps;
                if (!leftAlign && i < spaces % gaps) {
                    padding++;
                }
                line.append(" ".repeat(padding));
                line.append(words[start + i + 1]);
            }
            line.append(" ".repeat(maxWidth - line.length()));
            lines.add(line.toString());
            start = end;
        }
        return lines;
    }
}