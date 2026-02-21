package Hashing_DS;

import java.util.HashMap;
import java.util.TreeMap;

public class TreeMap_DS {
    public static void main(String[] args) {
        // Tree Map is Sorted Map --here sorting happens on the basis of keys not values. it is imlemented using red black tree.
        TreeMap<String, Integer> tm = new TreeMap<>();
        tm.put("India", 100);
        tm.put("China", 150);
        tm.put("US", 50);
        tm.put("Nepal", 45);


        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 45);

        System.out.println(hm);
        System.out.println(tm);
    }
}
