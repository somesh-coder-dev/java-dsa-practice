public class Strictly_IncreasSortedArray {
    public static boolean checkStrictlyIncreasing(int arr[], int idx) {
        if (idx == arr.length - 1) {
            return true;
        } else if ((arr[idx] < arr[idx + 1])) {
            return checkStrictlyIncreasing(arr, idx + 1);
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6 };
        boolean check = checkStrictlyIncreasing(arr, 0);
        System.out.println(check);

    }
}
