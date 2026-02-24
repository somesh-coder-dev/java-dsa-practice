public class FriendsPairingProblem {
    public static int friendsPairing(int n) {
        if (n == 1 || n == 2) {
            return n;
        }
        // kaam = choice
        // choice1: every friend remain single:
        /*
         * int sWays = friendsPairing(n - 1);
         * 
         * // choice2: each friend make pair with other one
         * int pWays = (n - 1) * friendsPairing(n - 2);
         * int totalWays = sWays + pWays;
         * return totalWays;
         */
        return friendsPairing(n - 1) + (n - 1) * friendsPairing(n - 2);
    }

    public static void main(String[] args) {
        System.out.println(friendsPairing(3));
    }
}
