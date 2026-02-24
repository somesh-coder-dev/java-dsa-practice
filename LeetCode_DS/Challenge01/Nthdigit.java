public class Nthdigit {
    public static int findNthDigit(int n) {
        int i = 1,digit=0;
        while (i <= n ) {
            digit = i % 10;
            i++;
        }
        
        return digit;

    }

    public static void main(String[] args) {
        System.out.println(findNthDigit(10));
    }
}
