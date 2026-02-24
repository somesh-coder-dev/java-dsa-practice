package Sorting;
import java.util.Arrays;
import java.util.Collections;

public class BuiltIn_Sort {
    
    public static void PrintArr(int[] arr) {
        // printing array of primitive data types:
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
       System.out.println();
}


public static void PrintArr(Integer[] arr) {
        // printing array of Integer object types:
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = { 5, 4, 1,3,2 };
        
        // Sorting for primitive data types:
        Arrays.sort(arr);
        // sorting all element in ascending order:
        // System.out.println("1:\n");
        // PrintArr(arr);
        
        // and for specific range in [start,end) where start is included and end is excluded:
        // Arrays.sort(arr, 0,3);
        // System.out.println("2:\n");
        // PrintArr(arr);
        
        // Sorting for Objects Data types:
        Integer brr[] = { 5, 4, 1, 3, 2 };// here we created integer object of elements in form of array = brr.
        Arrays.sort(brr, Collections.reverseOrder());
        // System.out.println("3:\n");
        // PrintArr(brr);
        
        // and for specific range in [start,end) where start is included and end is excluded:
        // Arrays.sort(brr, 0,3, Collections.reverseOrder());
        // System.out.println("4:\n");
        // PrintArr(brr);




    }
}