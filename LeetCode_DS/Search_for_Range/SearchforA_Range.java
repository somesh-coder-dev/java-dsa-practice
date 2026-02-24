package Search_for_Range;

import java.util.ArrayList;

public class SearchforA_Range {
    public static ArrayList<Integer> searchinRange(ArrayList<Integer> list, int target) {
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == target) {
                ans.add(i);
            }
        }
        return ans;
    }

    public static ArrayList<Integer> searchinRange(int arr[], int target) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = 0;
        while (n != arr.length - 1) {
            if (arr[n] == target) {
                ans.add(n);
            }
            n++;
        }
        return ans;
    }

    public static void main(String[] args) {
        /*
         * ArrayList<Integer> list = new ArrayList<>();
         * list.add(5);
         * list.add(7);
         * list.add(7);
         * list.add(8);
         * list.add(8);
         * list.add(10);
         * System.out.println(searchinRange(list, 8));
         */
        int arr[] = { 5, 7, 7, 8, 8, 10 };
        System.out.println(searchinRange(arr, 8));

    }
}
