package Hashing_DS;

import java.util.HashSet;

public class CountDistinctElement_Problem {
    public static void isCount(int num[]) {
        HashSet<Integer> set = new HashSet<>();
        for (Integer element : num) {
            set.add(element);
        }

        System.out.println(set.size());
}    public static void main(String[] args) {
    int num[] = { 4, 3, 2, 5, 6, 7, 3, 4, 2, 1 };
        isCount(num);
    }
} 
