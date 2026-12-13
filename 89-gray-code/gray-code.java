class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> codes = new ArrayList<>();
        int size = 1 << n;
        for (int i = 0; i < size; i++) {
            codes.add(i ^ (i >> 1));
        }
        return codes;
    }
}