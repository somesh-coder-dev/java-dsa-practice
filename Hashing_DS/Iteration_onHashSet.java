package Hashing_DS;

import java.util.HashSet;
import java.util.Iterator;

public class Iteration_onHashSet {
    public static void main(String[] args) {
        HashSet<String> cities  = new HashSet<>();

        // insert - O(1)
        cities.add("Lucknow");
        cities.add("Kanpur");
        cities.add("Gonda");
        cities.add("Basti");
        cities.add("Gorakhpur");
        cities.add("Chapra");
        cities.add("Barabanki");

        Iterator it = cities.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
