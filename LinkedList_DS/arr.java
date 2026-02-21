package LinkedList_DS;

import java.util.HashMap;

public class arr {
    public int numIdenticalPairs(int[] nums) {
        int goodPair = 0;

        /*
         * for (int i = 0; i < nums.length; i++) {
         * for (int j = i + 1; j < nums.length; j++) {
         * if (nums[i] == nums[j]) {
         * goodPair++;
         * }
         * }
         * }
         */

        HashMap<Integer, Integer> map = new HashMap<>(); // (Key) represent index and (Value) represent number
        for (int a : nums) {
            int friendCount = map.getOrDefault(a, 0);
            goodPair += friendCount;
            map.put(a, friendCount + 1);
        }
        return goodPair;
    }

    public static void main(String[] args) {
        arr a = new arr();
        int nums[] = { 1, 2, 3, 1, 1, 3 };
        int result = a.numIdenticalPairs(nums);
        System.out.println(result);
    }
}