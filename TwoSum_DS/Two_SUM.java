public class Two_SUM {
    static void brute_Force(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("index1: " + i + ",index2: " + j);
                }
            }
        }
    }

    static void better(int arr[], int target) {
    
    }

    static void optimal(int arr[], int target) {

    }

    public static void main(String[] args) {
        int arr[] = { 2, 7, 11, 15 }, target = 9;
        brute_Force(arr, target);
        better(arr, target);
        optimal(arr, target);
    }
}
