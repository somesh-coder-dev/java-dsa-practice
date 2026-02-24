/*
Pattern :1 Butterfly
*             * 
* *         * * 
* * *     * * * 
* * * * * * * * 
* * * * * * * * 
* * *     * * * 
* *         * * 
*             * 

Pattern :2 solidRhombus
        * * * * * 
      * * * * * 
    * * * * * 
  * * * * * 
* * * * * 

Pattern :3 Number Pyramid
    1 
   2 2
  3 3 3
 4 4 4 4
5 5 5 5 5

Pattern :4 Palindromic Pattern
        1 
      2 1 2 
    3 2 1 2 3 
  4 3 2 1 2 3 4 
5 4 3 2 1 2 3 4 5 

Pattern :5 DiamondofNumbers
      1 
    2 1 2 
  3 2 1 2 3 
4 3 2 1 2 3 4 
4 3 2 1 2 3 4 
  3 2 1 2 3 
    2 1 2 
      1 

Pattern :6 Diamond
      * 
    * * * 
  * * * * * 
* * * * * * * 
* * * * * * * 
  * * * * * 
    * * * 
      * 
 */

public class Advanced_Patterns {

    public static void Diamond(int n) {
        // OUTTER LOOPs:
        // Upper diamond:
        for (int i = 1; i <= n; i++) {
            // INNER LOOPS:
            // FIRST LOOP represents SPACES
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Second loop represent first half of numbers
            for (int j = i; j >= 1; j--) {
                System.out.print("* ");
            }
            // Third loop represent second half of numbers
            for (int k = 2; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Second OUTTER loop
        // Lower diamond:
        // OUTTER LOOP:
        for (int i = n; i >= 1; i--) {
            // INNER LOOPS:
            // FIRST LOOP represents SPACES
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Second loop represent first half of numbers
            for (int j = i; j >= 1; j--) {
                System.out.print("* ");
            }
            // Third loop represent second half of numbers
            for (int k = 2; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void DiamondofNumbers(int n) {
        // OUTTER LOOPs:
        // Upper diamond:
        for (int i = 1; i <= n; i++) {
            // INNER LOOPS:
            // FIRST LOOP represents SPACES
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Second loop represent first half of numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            // Third loop represent second half of numbers
            for (int k = 2; k <= i; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }

        // Second OUTTER loop
        // Lower diamond:
        // OUTTER LOOP:
        for (int i = n; i >= 1; i--) {
            // INNER LOOPS:
            // FIRST LOOP represents SPACES
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Second loop represent first half of numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            // Third loop represent second half of numbers
            for (int k = 2; k <= i; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }

    public static void Palindromic(int n) {
        // OUTTER LOOP:
        for (int i = 1; i <= n; i++) {
            // INNER LOOPS:
            // FIRST LOOP represents SPACES
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // Second loop represent first half of numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            // Third loop represent second half of numbers
            for (int k = 2; k <= i; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }

    public static void numberPyramid(int n) {
        // Outer Loop:
        for (int i = 1; i <= n; i++) {
            // INNER LOOPS:
            // First loop represent spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Second loop represent numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    public static void solidRhombus(int n) {
        for (int i = 1; i <= n; i++) {
            // INNER LOOPS:
            // FIRST LOOP represents SPACES
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            // SECOND LOOP represents STARS
            for (int k = 1; k <= n; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void butterfly(int n) {
        // Upper butterfly
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= 2 * n; j++) {
                if (j > i && j <= 2 * n - i) {
                    // IF's condition is used to count and print gap.
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();

        }
        // lower butterfly
        for (int i = n; i >= 1; i--) {

            for (int j = 1; j <= 2 * n; j++) {
                if (j > i && j <= 2 * n - i) {
                    // IF's condition is used to count and print gap.
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();

        }
    }

    public static void main(String[] args) {
        int n = 4;

        Palindromic(n);
        System.out.println();
        butterfly(n);
        System.out.println();
        DiamondofNumbers(n);
        System.out.println();
        numberPyramid(n);
        System.out.println();
        solidRhombus(n);
        System.out.println();
        Diamond(n);

    }

}
