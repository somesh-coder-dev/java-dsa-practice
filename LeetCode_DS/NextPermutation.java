import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class NextPermutation {
    public static void nextPermutation(int[] nums) {
        HashMap<Integer, ArrayList> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            
        }
}

public static void main(String[] args) {
        int nums[] =new int[3]; 
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < nums.length; i++) {
            System.out.println("enter your element" + i + ": ");
            nums[i] = sc.nextInt();
        }
        
        for (int i :nums) {
            System.out.print(i+" ");
        }
    }
}