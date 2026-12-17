class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> count = new HashMap<>();
        for (String word : (s1 + " " + s2).split(" ")) {
            count.merge(word, 1, Integer::sum);
        }
        List<String> result = new ArrayList<>();
        for (String word : count.keySet()) {
            if (count.get(word) == 1) result.add(word);
        }
        return result.toArray(new String[0]);
    }
}