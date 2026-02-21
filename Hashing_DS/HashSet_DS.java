package Hashing_DS;

import java.util.HashSet;

public class HashSet_DS {
    public static void main(String[] args) {
        // properties
        /*
         * no duplicates
         * unordered
         * Null is allowed
         */

        HashSet<Integer> set = new HashSet<>();

        // insert - O(1)
        set.add(5);
        set.add(5);
        set.add(6);
        set.add(1);
        set.add(2);
        set.add(2);
        set.add(3);

        // print set
        System.out.println(set);

        // contains - O(1)
        System.out.println(set.contains(6));
        System.out.println(set.contains(100));

        // remove - O(1)
        System.out.println(set.remove(3));

        // modified set
        System.out.println(set);
    }
}
