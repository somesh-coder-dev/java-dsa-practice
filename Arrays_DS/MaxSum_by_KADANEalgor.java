package Arrays_DS;

public class MaxSum_by_KADANEalgor {
    /* optimize way : time complexity O(N) */
    public static void maxsum_Kadanes(int nums[]) {
        int maxsum = Integer.MIN_VALUE;
        int currsum = 0;
        for (int i = 0; i < nums.length; i++) {
            currsum += nums[i];
            currsum = Math.max(currsum, 0);
            maxsum = Math.max(maxsum, currsum);
        }
        System.out.println("Max SubArray sum : "+maxsum);
    }

    public static void main(String[] args) {
        int nums[] = { -2, -3, -4, -1, -2, 1, 5, -3 };
        maxsum_Kadanes(nums);
    }
}
