package Stack_DS;

import java.util.Stack;

public class ReverseofString_usingStack {
    public static void reverseString(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while (idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }
        
        StringBuilder result = new StringBuilder("");
        while (!s.isEmpty()) {
            result.append(s.pop());
        }
        System.out.println(result.toString());
    }

    public static void main(String[] args) {
        reverseString("HelloWorld");
        
    }
}
