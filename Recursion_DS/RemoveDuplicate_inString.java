public class RemoveDuplicate_inString {
    public static boolean[] map = new boolean[26];
    public static void removeDuplicate_inString(String str,String newString,int idx) {   
        if (idx == str.length()) {
            System.out.println(newString);
            return;
        }
        char currChar = str.charAt(idx);
        if (map[currChar-'a']) {

            removeDuplicate_inString(str, newString, idx+1);
        } else {
            newString += currChar;
            map[currChar - 'a'] = true;
            removeDuplicate_inString(str, newString, idx+1);
        }
    }
    

    public static void main(String[] args) {
        String str = "abbccda";
        removeDuplicate_inString(str, "", 0);
    }
}
