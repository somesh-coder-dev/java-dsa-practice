public class TilingProblem {
    public static int waysToFillTiles(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        // kaam = choice
        // vertical choice
        int vWays = waysToFillTiles(n - 1);

        // horizontal choice
        int hWays = waysToFillTiles(n - 2);

        int totalWays = vWays + hWays;
        return totalWays;
    }

    public static void main(String[] args) {
        System.out.println(waysToFillTiles(3));
    }
}