public class StackHeight {
    public static int squareOf_AtopowB(int x, int n) {
        // space complexity (s)=O(n)
        if (n == 0) {
            return 1;
        } else if (x == 0) {
            return 0;
        } else if (x == 1) {
            return 1;
        } else {
            return x * (squareOf_AtopowB(x, n - 1));
        }

    }
    public static int squareOf_AtopowBButOptimalSpace(int x ,int n) {
    // space complexity = s= O(logn)
        if (n == 0) {
            return 1;
        } else if (x == 0) {
            return 0;
        } else if (n % 2 == 0) {
            // for even powers (n)
            return x*squareOf_AtopowBButOptimalSpace(x, n/2)*squareOf_AtopowBButOptimalSpace(x, n/2);
        } else {
            // for odd powers (n)
            return x  * squareOf_AtopowBButOptimalSpace(x, n / 2) * squareOf_AtopowBButOptimalSpace(x, n / 2);
        }

    }

    public static void main(String[] args) {
        // print x^n
        int x = 2;
        int n = 5;
        int value = squareOf_AtopowB(x, n);
        System.out.println(value);

    }
}
