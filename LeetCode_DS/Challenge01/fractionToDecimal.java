import java.util.HashMap;

public class fractionToDecimal {
    public static String fractionToDecimalString(int numerator, int denominator) {
        if (numerator==0) {
            return "0";
        } else if (denominator == 0) {
            return "Undefined";
        }
        StringBuilder result = new StringBuilder();
        // check numerator or denominator is negative
        if ((numerator < 0) ^ (denominator < 0)) {
            result.append("-");
        }
        
        long num = Math.abs((long) numerator);
        long denom = Math.abs((long) denominator);

        result.append(num / denom);
        long remainder = num % denom;
        if (remainder==0) {
            return result.toString();
        }
        result.append(".");

        HashMap<Long, Integer> remainderPositions = new HashMap<>();
        remainderPositions.put(remainder, result.length());
        while (remainder != 0) {
            remainder *= 10;
            result.append(remainder / denom);
            remainder %= denom;
            if (remainderPositions.containsKey(remainder)) {
                int idx = remainderPositions.get(remainder);
                result.insert(idx, "(");
                result.append(")");
                break;
            } else {
                remainderPositions.put(remainder, result.length());
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        // System.out.println(fractionToDecimalString(1, 2));
        // System.out.println(fractionToDecimalString(2, 1));
        // System.out.println(fractionToDecimalString(4, 333));
        System.out.println((4 < 0) ^ (-5 < 0));

    }
}