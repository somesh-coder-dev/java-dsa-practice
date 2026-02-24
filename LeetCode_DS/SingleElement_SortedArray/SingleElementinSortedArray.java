package SingleElement_SortedArray;

public class SingleElementinSortedArray {
    public static int SingleElement(int arr[]) {
        // Space Complexity (s) = O(1)
        int ans = 0;
        for (int i : arr) { 
            ans ^= i;
        }
        return ans;

    }

    public static void main(String[] args) {
        int arr[] = { 1, 1, 2, 3, 3, 4, 4, 8, 8 };
        int a = SingleElement(arr);
        int brr[] = { 3, 3, 7, 7, 10, 11, 11 };
        int b = SingleElement(brr);
        System.out.println("a :" + a);
        System.out.println("b :" + b);

    }
}
