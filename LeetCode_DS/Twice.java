import java.util.HashSet;

public class Twice {
    public static boolean checkTwice(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            } else {
                set.add(num);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 1 };
        // int nums[] = { 1,2,3,4 };
        System.out.println(checkTwice(nums));

    }
}
