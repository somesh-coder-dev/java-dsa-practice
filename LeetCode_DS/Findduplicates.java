

public class Findduplicates {
    /* brute force way: O(n^2) */
    public static int findDuplicates(int[] nums) {
        boolean arr[] = new boolean[nums.length];
        for (int num : nums) {
            if (arr[num]) {
                return num;
            } else {
                arr[num] = true;
            }
        }
        return -1;
    }
   

    public static void main(String[] args) {
        // int[] nums = { 1, 3, 4, 2, 2 };
        int[] nums = { 3, 1, 3, 4, 2 };
        // int[] nums = { 3,3,3,3,3 };
        System.out.println(findDuplicates(nums));
    }

    
}