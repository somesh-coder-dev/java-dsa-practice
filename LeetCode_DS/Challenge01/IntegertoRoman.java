import java.util.HashMap;

public class IntegertoRoman {
    public static String intToString(int nums) {
        HashMap<Integer, Character> map = new HashMap<>();
        map.put(1, 'I');
        map.put(5, 'V');
        map.put(10, 'X');
        map.put(50, 'L');
        map.put(100, 'C');
        map.put(500, 'D');
        map.put(1000, 'M');
        String result = "";
        for (int i = map.size()-1; i >=0&&nums!=0; i++) {
         
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(intToString(3749));
        System.out.println(intToString(58));
        System.out.println(intToString(1994));
    }
}
