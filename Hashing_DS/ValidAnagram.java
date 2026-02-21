package Hashing_DS;

import java.util.HashMap;

public class ValidAnagram {
    public static boolean isvalidAnagram(String s, String k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < k.length(); i++) {
            char ch = k.charAt(i);
            if (map.get(ch) != null) {
                if (map.get(ch) == 1) {
                    map.remove(ch);
                } else {
                    map.put(ch, map.getOrDefault(ch, map.get(ch)) - 1);
                }
            }
        }

        return map.isEmpty();
    }

    public static void main(String[] args) {
        String s1 = new String("race");
        String s2 = new String("heart");
        String s3 = new String("tulip");

        System.out.println(isvalidAnagram(s1, "cear"));
        System.out.println(isvalidAnagram(s2, "art"));
        System.out.println(isvalidAnagram(s3, "tliup"));

    }
}
