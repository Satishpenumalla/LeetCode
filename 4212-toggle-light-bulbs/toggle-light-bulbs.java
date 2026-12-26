class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        List<Integer> result = new ArrayList<>();
        for (int bulb = 1; bulb <= 100; bulb++) {
            if (on[bulb]) result.add(bulb);
        }
        return result;
    }
}