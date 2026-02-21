package Hashing_DS;

import java.util.TreeSet;

public class TreeSet_DS {

    public static void main(String[] args) {
        // Treeset is sorted in ascending order by default
        // null values are not allowed

        TreeSet<String> cities = new TreeSet<>();
        cities.add("Lucknow");
        cities.add("Kanpur");
        cities.add("Gonda");
        cities.add("Basti");
        cities.add("Gorakhpur");
        cities.add("Chapra");
        cities.add("Barabanki");

        System.out.println(cities);
    }
}