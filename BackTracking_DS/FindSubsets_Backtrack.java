package BackTracking_DS;

public class FindSubsets_Backtrack {
    public static void findSubsets(String str, String ans, int idx) {
        // base case
        if (idx == str.length()) {
            System.out.print(ans + " ");

            return;
        }

        // recursion
        // Yes to come in subset: choice Yes
        findSubsets(str, ans + str.charAt(idx), idx + 1);

        // NO one want to come : choice No
        findSubsets(str, ans, idx + 1);
    }

    public static void main(String[] args) {
        String str = "abc";
        findSubsets(str, "", 0);
    }
}