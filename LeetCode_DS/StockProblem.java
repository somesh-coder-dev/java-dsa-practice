import java.util.HashMap;

public class StockProblem {
    /* brute force : t=O(n^2) */
    /*
     * public static int maxProfit(int[] prices) {
     * int maxprofit = 0;
     * for (int i = 0; i < prices.length; i++) {
     * for (int j = i + 1; j < prices.length; j++) {
     * int currProfit = prices[j] - prices[i];
     * if (currProfit > maxprofit) {
     * maxprofit = currProfit;
     * }
     * }
     * }
     * return maxprofit;
     * 
     * }
     */

    public static int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            }
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        // int[] prices = { 7, 1, 5, 3, 6, 4 };
        int[] prices = { 7, 6, 4, 3, 1 };
        System.out.println(maxProfit(prices));
        ;
    }
}