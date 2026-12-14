class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        search(num, target, 0, 0, 0, "", result);
        return result;
    }
    private void search(String s, int target, int start, long total, long last, String path, List<String> result) {
        if (start == s.length()) {
            if (total == target) {
                result.add(path);
            }
            return;
        }
        long value = 0;
        for (int i = start; i < s.length(); i++) {
            if (i > start && s.charAt(start) == '0') {
                break;
            }
            value = value * 10 + s.charAt(i) - '0';
            if (start == 0) {
                search(s, target, i + 1, value, value, "" + value, result);
            } else {
                search(s, target, i + 1, total + value, value, path + "+" + value, result);
                search(s, target, i + 1, total - value, -value, path + "-" + value, result);
                search(s, target, i + 1, total - last + last * value, last * value, path + "*" + value, result);
            }
        }
    }
}