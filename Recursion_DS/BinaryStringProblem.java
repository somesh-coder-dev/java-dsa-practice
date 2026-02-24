public class BinaryStringProblem {
    public static void binaryString(int n, int lastPlace, String str) {
        if (n==0) {
            System.out.println(str);
            return;
        }
        //    kaam = choice
        // choice = 1 or 0.
        binaryString(n-1, 0, str+("0"));
        if (lastPlace == 0) {
            binaryString(n-1, 1, str+("1"));
        } 

    }

    public static void main(String[] args) {
        // binary string only contains 0 and 1 ,like str = "011101100".
       binaryString(5, 0, "");
    }
}
