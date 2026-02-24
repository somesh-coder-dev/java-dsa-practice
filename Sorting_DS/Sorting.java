package Sorting;

public class Sorting {
    public static void printArray(int arr[]) {
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }

    public static void bubble(int arr[]) {

        // time complexity (t) = n(n-1) = O(n^2)
        // space complexity (s) = 1+1+1 = O(1)
        for (int i = 0; i < arr.length - 1; i++) {// t = n-1 ,s=1
            int temp; // s=1
            for (int j = 0; j < arr.length - 1 - i; j++) { // t= n(n-1),s=1
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

    }

    public static void selectionSort(int arr[]) {
        // time complexity(t) = O(n^2)
        // space complexity(s) =1+2+1=4=O(1)
        for (int i = 0; i < arr.length; i++) { // t=n,s=1
            int min = i, temp;// s=2
            for (int j = i + 1; j < arr.length; j++) { // t=(n^2),s=1
                if (arr[j] < arr[min]) {
                    temp = arr[j];
                    arr[j] = arr[min];
                    arr[min] = temp;
                }
            }
        }
    }

    public static void InsertionSort(int arr[]) {
        // time complexity(t)= O(n)
        // space complexity(s)= 1+2=3=O(1)
        for (int i = 0; i < arr.length; i++) {// t = n,s=1
            int key = arr[i], // s=2
                    j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;

            }
            arr[j + 1] = key;
        }
    }


    public static void main(String[] args) {
        int arr[] = { 7, 8, 3, 1, 2 };
        // bubble(arr);
        selectionSort(arr);
        // InsertionSort(arr);
        printArray(arr);
    }
}