public class dividetwoInteger {
    public static int divide(int dividend, int divisor) {
        // int quotient = dividend/divisor;
        int quotient = 0;
        while (dividend > divisor && divisor >= 1) {
            dividend = dividend - divisor;
            quotient++;
        }
        while (dividend > divisor && divisor <= -1) {
            dividend = dividend + divisor;
            quotient++;
        }
        if (quotient < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        } else if (quotient > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return quotient;
    }

    public static void main(String[] args) {
        System.out.println(divide(10, 3));
        System.out.println(divide(7, -3));
    }
}