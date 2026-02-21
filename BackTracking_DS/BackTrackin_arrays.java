package BackTracking_DS;

public class BackTrackin_arrays {
    public static void changeArr(int arr[], int idx, int val) {
        // base case
        if (idx == arr.length) {
            printArray(arr);
            System.out.println();
            return;
        }

        // recursion
        arr[idx] = val;
        changeArr(arr, idx + 1, val + 1);
        arr[idx] = arr[idx] - 2;
    }

    public static void printArray(int arr[]) {

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        int arr[] = new int[5];
        changeArr(arr, 0, 1);
        printArray(arr);
    }
}
