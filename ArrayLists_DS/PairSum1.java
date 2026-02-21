package ArrayLists_DS;

import java.util.ArrayList;

public class PairSum1 {
    /*
     public static ArrayList<ArrayList<Integer>> targetsum1(ArrayList<Integer>
     list, int target) {
     // brute force: time complexity :O(N^2)
     ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
     for (int i = 0; i < list.size(); i++) {
     for (int j = i + 1; j < list.size(); j++) {
     if (list.get(i) + list.get(j) == target) {
     ArrayList<Integer> subList = new ArrayList<>();
     subList.add(list.get(i));
     subList.add(list.get(j));
     ans.add(subList);
     break;
     }
     }
     }
     return ans;
     }
     */

    public static boolean targetsum1(ArrayList<Integer> list, int target) {

        int left = 0, right = list.size() - 1;
        while (left < right) {
            // we can take condition as: left != right
            if (list.get(left) + list.get(right) == target) {
                // condition : if  pairsum == target then return true
                return true;
            } else if (list.get(left) + list.get(right) < target) {
                // condition: if pairsum < target then increase left pointer
                left++;
            } else {
                // condition: if pairsum> target then decrease right pointer
                right--;
            }
        }
        return false;
        
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(targetsum1(list, 5));
    }
}
