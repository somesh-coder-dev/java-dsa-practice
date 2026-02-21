package Arrays_DS;

public class PairsinanArray {
    /*brute force way time complexity of O(n^2) */
    public static void PrintPairs(int nums[]) {
        int totalPair = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                System.out.print("(" + nums[i] + "," + nums[j] + ")");
                totalPair++;
            }
            System.out.println();
        }
        System.out.println("\nTotal Pairs are : "+totalPair);
    }

    public static void main(String[] args) {
        int nums[] = { 2, 4, 6, 8, 10 };
        PrintPairs(nums);
    }

}