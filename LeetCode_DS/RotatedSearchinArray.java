public class RotatedSearchinArray {

    public static int search(int nums[], int target, int left, int right) {
        int mid = left + right / 2;
        
        while (left <= right) {
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] >= target && nums[mid] <= nums[left]) {

            }
        }
    }

    public static void main(String[] args) {
        int nums[] = { 4, 5, 6, 7, 0, 1, 2 };
        int target = 0;

    }
}
