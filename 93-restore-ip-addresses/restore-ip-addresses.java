class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        build(s, 0, new ArrayList<>(), result);
        return result;
    }
    private void build(String s, int start, List<String> parts, List<String> result) {
        if (parts.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }
        for (int end = start + 1; end <= s.length() && end <= start + 3; end++) {
            String part = s.substring(start, end);
            if (part.length() > 1 && part.startsWith("0")) {
                break;
            }
            if (Integer.parseInt(part) > 255) {
                break;
            }
            parts.add(part);
            build(s, end, parts, result);
            parts.remove(parts.size() - 1);
        }
    }
}