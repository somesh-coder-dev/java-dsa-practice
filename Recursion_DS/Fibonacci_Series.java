

public class Fibonacci_Series {

    public static void fiboseries(int a, int b, int terms) {
        if (terms == 0) {
            return;// if we printed all terms
        }
        int c = a + b;
        System.out.println(c);
        fiboseries(b, c, terms-1);

    }

    public static void main(String[] args) {
        int a = 0, b = 1, terms = 9;
        System.out.println(a);
        System.out.println(b);
        fiboseries(a, b, terms);
    }

}