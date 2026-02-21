package Arrays_DS;

public class PrintSubarrays {
    public static void printSubarrays(int nums[]) {
        // bruteforce : time complexity = O(n^3)
        int totalsubArrays = 0, maxsumofSubarray = Integer.MIN_VALUE, minsumofSubarray = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int start = i;
            for (int j = i; j < nums.length; j++) {
                int end = j;
                int sumofSubarray = 0;
                for (int k = start; k <= end; k++) {
                    System.out.print(nums[k] + " ");// subarray
                    sumofSubarray += nums[k];
                }
                // print sum of all sub arrays:
                // System.out.println("\nsum of sub arrays: "+sumofSubarray);
                maxsumofSubarray = Math.max(maxsumofSubarray, sumofSubarray);
                minsumofSubarray = Math.min(minsumofSubarray, sumofSubarray);
                totalsubArrays++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("\ntotal sub array: " + totalsubArrays);
        System.out.println("max sum of subarrays: " + maxsumofSubarray);
        System.out.println("min sum of subarrays: " + minsumofSubarray);
    }

    public static void main(String[] args) {
        // int nums[] = { 2, 4, 6, 8, 10 };
        int nums[] = { 1, -2, 6, -1, 3 };
        printSubarrays(nums);
    }
}
