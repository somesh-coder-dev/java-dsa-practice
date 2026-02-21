package Hashing_DS;    

import java.util.HashMap;

public class HashMapIntro {

    public static void main(String[] args) {
        // Creates Unordered Map --> element donot have any order of insertion and other . random
        HashMap<String, Integer> hm = new HashMap<>();

        // Insert -O(1)
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);

        // Print
        System.out.println(hm); 

        // Get -O(1)
        int population = hm.get("India");
        System.out.println(population);

        System.out.println(hm.get("Tom Cruise"));

        // ContainsKey -O(1)
        System.out.println(hm.containsKey("India")); // true
        System.out.println(hm.containsKey("Tom Cruise")); // false

        // remove -O(1)
        System.out.println(hm.remove("India"));
        System.out.println(hm);
       
        // Size 
        System.out.println(hm.size());

        // Clear Map
        hm.clear();
        
        // Is Empty
        System.out.println(hm.isEmpty());

    }
}