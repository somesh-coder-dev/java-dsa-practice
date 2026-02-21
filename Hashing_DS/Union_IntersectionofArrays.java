package Hashing_DS;

import java.util.HashSet;

public class Union_IntersectionofArrays {
    public static void intersection_And_union(int arr[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();
        for (int elem : arr) {
            set.add(elem);
        }
        for (int elem : arr2) {
            set.add(elem);
        }

        System.out.println("union: " + set + "  with count =" + set.size());

        set.clear();
        for (int elem : arr) {
            set.add(elem);
        }

        int count = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (set.contains(arr2[i])) {
                count++;
                set.remove(arr2[i]);
            }
        }
        System.out.println("intersection =" + set + "  with count =" + count);

    }

    public static void main(String[] args) {
        int arr1[] = { 7, 3, 9 };
        int arr2[] = { 6, 3, 9, 2, 9, 4 };
intersection_And_union(arr1, arr2);
    }
}