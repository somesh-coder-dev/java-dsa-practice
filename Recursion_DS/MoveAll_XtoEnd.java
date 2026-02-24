public class MoveAll_XtoEnd {
    public static void moveallToEnd(String str, char targetChar, int idx, int count, String newString) {

        if (idx == str.length() ) {
            for (int i = 0; i < count;i++){
                newString +=targetChar;
            }
            System.out.println(newString);
            return;
        }
        char currChar = str.charAt(idx);
        if (currChar == targetChar) {
            count++;
            moveallToEnd(str, targetChar, idx + 1, count, newString);
        } else {
            newString += currChar;
            moveallToEnd(str, targetChar, idx + 1, count, newString);
        }
    }

    public static void main(String[] args) {
        String str = "axbcxxd";
        moveallToEnd(str, 'x', 0, 0, "");

    }
}
