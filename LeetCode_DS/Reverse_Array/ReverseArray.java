package Reverse_Array;

public class ReverseArray {
    public static void reverseArray_best(int arr[]) {
        int first = 0, last = arr.length - 1;
        while (first < last) {
            int temp = arr[first];
            arr[first] = arr[last];
            arr[last] = temp;
            first++;
            last--;
        }

    }

    public static void reverseString(String s, int idx) {
        if (idx == 0) {
            System.out.print(idx);
            return;
        }
        System.out.print(s.charAt(idx));
        reverseString(s, idx - 1);
    }
    public static void main(String[] args) {
        // int arr[] = { 2, 4, 6, 8, 10 };
        int arr[] = { 2, 9, 3, 7, 5, 6, 1 };
        reverseArray_best(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        }

    }
}