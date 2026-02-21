package Hashing_DS;

import java.util.HashMap;
import java.util.Set;

public class MajorityElement {
    public static void majorityElements(int nums[]) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            /*
             * if (map.containsKey(nums[i])) {
             * map.put(nums[i], map.get(nums[i]) + 1);
             * } else {
             * map.put(nums[i], 1);
             * }
             * 
             */
            // this function is like get function but get function returns value if exist or returns null when not.
            // but this function returns a default value if key not exist or returns value of that key.
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        // Iterate
        Set<Integer> keys = map.keySet();
        for (Integer key : keys) {
            if (map.get(key) > nums.length / 3) {
                System.out.print(key+" ");
            }
        }
System.out.println();
    }

    public static void main(String[] args) {
        int nums1[] = { 1, 3, 2, 5, 1, 3, 1, 5, 1 };
        int nums2[] = { 1, 2 };
        majorityElements(nums1);
        majorityElements(nums2);

    }
}
