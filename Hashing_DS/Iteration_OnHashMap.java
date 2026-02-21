package Hashing_DS;

import java.util.HashMap;
import java.util.Set;

public class Iteration_OnHashMap {
    public static void main(String[] args) {
        /* Iteration on HashMap */
        HashMap<String, Integer> hm = new HashMap<>();

        // Insert -O(1)
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Indonesia", 6);
        hm.put("Nepal", 5);

        // Iterate
        Set<String> keys = hm.keySet();
        // System.out.println(keys);

        for (String k : keys) {
            System.out.println("key= "+k+",value= "+hm.get(k));
        }
    }
}
