package Arrays_DS;

/*
 * Description: formula to apply prefix sum in finding max sum of subarrays.
 */
public class MaxSubarraySum {
    public static void Maxsumby_Prefixsum(int nums[]) {
        /* better time complexity : O(N^2) */
        int currSum = 0, maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[nums.length];
        prefix[0] = nums[0];

        // calculate prefix array:
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            int start = i;
            for (int j = i; j < nums.length; j++) {
                int end = j;
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                maxSum = Math.max(currSum, maxSum);

            }
        }
        System.out.println("Max Sum: " + maxSum);
    }

    public static void Minsumby_Prefixsum(int nums[]) {
        int currSum = 0, minSum = Integer.MAX_VALUE;
        int prefix[] = new int[nums.length];
        prefix[0] = nums[0];

        // calculate prefix array:
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        for (int i = 0; i < nums.length; i++) {
            int start = i;
            for (int j = i; j < nums.length; j++) {
                int end = j;
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                minSum = Math.min(currSum, minSum);

            }
        }
        System.out.println("Minx Sum: " + minSum);
    }

    public static void main(String[] args) {
        int nums[] = { 1, -2, 6, -1, 3 };
        Maxsumby_Prefixsum(nums);
    
        Minsumby_Prefixsum(nums);
    }
}
