package SearchRotatedSortedArray;

public class SearchRoatedSortedArray {
    public static int searchInRotated(int arr[], int target, int si, int ei) {
        if (si > ei) {
            return -1;
        }
        int mid = si + (ei - si) / 2;
        // Case :: target found!
        if (arr[mid] == target) {
            return mid;
        }

        // Case :: mid lies on L1:
        if (arr[si] <= arr[mid]) {
            if (arr[si] <= target && target <= arr[mid]) {
                // Case :: Left of L1:
                return searchInRotated(arr, target, si, mid - 1);
            } else {
                // Case :: Right of L1:
                return searchInRotated(arr, target, mid + 1, ei);
            }
        }
        // Case :: mid lies on L2:
        else {

            if (arr[mid] <= target && target <= arr[ei]) {
                // Case :: right of L2:
                return searchInRotated(arr, target, mid + 1, ei);

            } else {
                // Case :: Left of L2:
                return searchInRotated(arr, target, si, mid - 1);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println(searchInRotated(arr, 0, 0, arr.length - 1));
    }
}
