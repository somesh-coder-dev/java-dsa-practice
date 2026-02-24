public class ReverseOfString {
    public static void reverseString(String s, int idx) {
        if (idx==0) {
            System.out.print(idx);
            return;
        }
        System.out.print(s.charAt(idx));
        reverseString(s, idx-1);
    }
    public static void main(String[] args) {
        String str = "SAMOSA";
        reverseString(str,str.length()-1);
    }
}
