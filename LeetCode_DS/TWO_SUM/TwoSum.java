package TWO_SUM;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
   

    public static int[] better(int nums[], int target) {
        // space complexity (s) =O(n)
        // time complexity(t) = O(n+logn)
        Arrays.sort(nums);// t = O(log(n))
        int beg = 0, end = nums.length - 1;
        int ans[] = new int[2];

        while (beg < end) {// t = O(n)
            int mid = nums[beg] + nums[end];
            if (mid > target) {
                end -= 1;
            } else if (mid < target) {
                beg += 1;
            } else {
                ans[0] = beg;
                ans[1] = end;
                break;
            }
        }
        return ans;

    }

    public static int[] best(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
       int ans[] = new int[2];
        for (int i = 0; i < nums.length; i++) {
            int first = nums[i];
            int second = target - first;
            if (map.containsKey(second)) {
                ans[0] = i;
                ans[1] = map.get(second);
                break;
            } else {
                map.put(first, i);
            }

        }
        return ans;

    }

    public static void main(String[] args) {
        int[] nums = { 3,2,4 };
        // int ans[] = bruteForce(nums, 9);
        int ans[] = best(nums, 6);
        // numsayList<Integer> ans = best(nums, 9);
        // System.out.println(ans);
        for (int i : ans) {
            System.out.print(i+" ");
        }
    }
}