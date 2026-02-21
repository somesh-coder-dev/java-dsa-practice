package Hashing_DS;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class LinkedHashMap_DS {
    public static void main(String[] args) {
        // Creates an ordered Map which  data is stored happens according insertion order and implemented by doubly Linked list.
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 100);
        lhm.put("China", 150);
        lhm.put("US", 50);

        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);

        System.out.println(lhm);
        System.out.println(hm);
    }
}
