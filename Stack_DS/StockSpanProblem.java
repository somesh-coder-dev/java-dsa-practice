package Stack_DS;

import java.util.Stack;

public class StockSpanProblem {
    public static int stockspan(Stack<Integer> s) {
        int prevPrice = Integer.MAX_VALUE, days = 0;
        while (s.isEmpty()) {
            int todaysPrice = s.pop();
            if (prevPrice <= todaysPrice) {
                days++;
            }
            prevPrice = Math.min(prevPrice, todaysPrice);
        }
        return days;
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(100);
        s.push(80);
        s.push(60);
        s.push(70);
        s.push(60);
        s.push(85);
        s.push(100);
        System.out.println(stockspan(s));
    }
}
