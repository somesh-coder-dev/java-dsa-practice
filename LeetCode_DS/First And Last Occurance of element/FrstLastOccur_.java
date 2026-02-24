public class FrstLastOccur_ {
    public static int first = -1;
    public static int last = -1;

    public static void find_Occurance(String str, int idx, char targetChar) {
        if (idx == str.length()) {
            System.out.println(first);
            System.out.println(last);
            return;
        }

        char currChar = str.charAt(idx);
        if (currChar == targetChar) {
            if (first == -1) {
                first = idx;
            } else {
                last = idx;
            }
        }
        find_Occurance(str, idx + 1, targetChar);
    }

    public static void main(String[] args) {
        String str = "abaacdaefaah";
        find_Occurance(str, 0, 'a');

    }
}
