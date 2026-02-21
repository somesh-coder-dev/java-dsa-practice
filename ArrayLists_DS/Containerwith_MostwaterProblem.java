package ArrayLists_DS;

import java.util.ArrayList;

public class Containerwith_MostwaterProblem {
    public static int mostwater_BF(ArrayList<Integer> height) {
        /* Brute force way: time complexity= O(N^2) */
        int ans = 0;
        for (int i = 0; i < height.size(); i++) {
            for (int j = height.size() - 1; j >= 0; j--) {
                if (i > j || i == j) {
                    break;
                }
                int he = Math.min(height.get(i), height.get(j));
                int wd = j - i;
                int currWater = he * wd;
                ans = Math.max(currWater, ans);

            }
        }
        return ans;
    }

    public static int mostwater_B(ArrayList<Integer> height) {
        /* best way : time complexity O(N) */
        int ans = 0, currWater = 0, left = 0, right = height.size() - 1;
        while (left < right) {

            int he = Math.min(height.get(left), height.get(right));
            int wd = right - left;
            currWater = he * wd;
            ans = Math.max(currWater, ans);

            if (height.get(left)<height.get(right)) {
                left++;
            } else {
                right--;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        // System.out.println(mostwater_BF(height));
        System.out.println(mostwater_B(height));
    }
}
