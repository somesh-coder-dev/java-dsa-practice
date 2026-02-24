public class RecursionBasic {
    public static void Print_reverseNum(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        Print_reverseNum(n - 1);
    }

    public static void PrintNum(int n) {
        if (n == 6) {
            return;
        }
        System.out.println(n);
        PrintNum(n + 1);
    }

    public static void sumto_N(int i,int n) {
        int sum = 0;
        if (i == n) {
            sum += i;
            System.out.println("sum is: "+sum);
            return;
        }
        sum += i;
        sumto_N(i+1,n);
      
    }

    public static void main(String[] args) {
        int n = 5;
        // Print_reverseNum(n);
        // PrintNum(n);
        sumto_N(1,5);
    }
}