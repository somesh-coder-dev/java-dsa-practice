package MoveZeroesToEnd;

public class MoveZeroesProblem {

    public static void moveZeroes(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == 0 && nums[j] != 0) {
                    nums[i] = nums[j];
                    nums[j] = 0;
                }
            }
        }
    }

    public static void movezeroes(int[] nums) {
        int first = 0, last = nums.length - 1;
        while (first < last) {
            if (nums[first] == 0 && nums[last] != 0) {
                nums[first] = nums[last];
                nums[last] = 0;
                first++;
                last--;
            }
            first++;
        }
    }

    public static void moveZero(int nums[]) {
        if (nums.length == 0 || nums.length == 1) {
            return;
        }
        int zp = 0, nzp = zp + 1;
        while (zp < nums.length && nzp < nums.length && zp < nzp) {
            if (nzp<zp) {
                
            }
        }

    }

    public static void main(String[] args) {
        int nums[] = { 0, 1, 0, 3, 12 };
        moveZero(nums);
        // for (int i : nums) {
        // System.out.println(i);
        // }
    }
}