import java.util.HashMap;

public class RomantoInteger {
    public static int romanToInt(String str) {
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        int ans = 0;
     for (int i = 0; i <str.length(); i++) {
        if (map.containsKey(str.charAt(i))) {
            ans += map.get(str.charAt(i));
        }
     }
        return ans;

    }

    public static void main(String[] args) {
        System.out.println(romanToInt("III"));
        System.out.println(romanToInt("LVIII"));
        System.out.println(romanToInt("MCMXCIV"));
    }
}