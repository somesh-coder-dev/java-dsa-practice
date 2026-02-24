package Reverse_Array;

public class DeleteElement_inArray {
    public static void remove(int arr[]) {
    for (int i = 0; i < arr.length; i++) {
        arr[i]--;
    }
}
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6 };
        for (int i : arr) {
            System.out.print(i + " ");
        }
        remove(arr);
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}