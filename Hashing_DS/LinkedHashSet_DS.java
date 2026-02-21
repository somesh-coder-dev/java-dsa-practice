package Hashing_DS;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class LinkedHashSet_DS {
    public static void main(String[] args) {
        // Ordered using DLL
        HashSet<String> cities  = new HashSet<>();

        // insert - O(1)
        cities.add("Lucknow");
        cities.add("Kanpur");
        cities.add("Gonda");
        cities.add("Basti");
        cities.add("Gorakhpur");
        cities.add("Chapra");
        cities.add("Barabanki");
        System.out.println(cities);
        
        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        lhs.add("Lucknow");
        lhs.add("Kanpur");
        lhs.add("Gonda");
        lhs.add("Basti");
        lhs.add("Gorakhpur");
        lhs.add("Chapra");
        lhs.add("Barabanki");

        System.out.println(lhs);

        

    }
}
