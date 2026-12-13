class Solution {
    public int maxProfit(int k, int[] prices) {
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);
        for (int price : prices) {
            for (int trade = 1; trade <= k; trade++) {
                buy[trade] = Math.max(buy[trade], sell[trade - 1] - price);
                sell[trade] = Math.max(sell[trade], buy[trade] + price);
            }
        }
        return sell[k];
    }
}