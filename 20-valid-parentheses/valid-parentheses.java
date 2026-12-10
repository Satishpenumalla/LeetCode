class Solution {
    public boolean isValid(String s) {
if (s.length() % 2 != 0) return false;
Deque<Character> stack = new ArrayDeque<>();
for (char c : s.toCharArray()) if (c == 40) stack.push((char) 41);
else if (c == 123) stack.push((char) 125);
else if (c == 91) stack.push((char) 93);
else if (stack.isEmpty() || stack.pop() != c) return false;
return stack.size() == 0;
    }
}