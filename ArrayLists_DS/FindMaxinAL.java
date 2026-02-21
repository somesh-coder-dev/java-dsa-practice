package ArrayLists_DS;

import java.util.ArrayList;

public class FindMaxinAL {
    public static void maxinAL(ArrayList<Integer> list) {
        int maxElement = Integer.MIN_VALUE;
        for (int i = 0; i < list.size(); i++) {
            maxElement = Math.max(maxElement, list.get(i));
        }
        
        System.out.println(maxElement);
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        maxinAL(list);
    }
}
