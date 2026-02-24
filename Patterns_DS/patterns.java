/*
Pattern 1:
* * * * *
* * * * *
* * * * *
* * * * *

Pattern 2:
* * * * *
*       *
*       *
* * * * *

Pattern 3:
*
* *
* * *
* * * *

Pattern 4:
* * * *
* * *
* *
*

Pattern 5:

      * i=1,j=i,if j!=i print space 
    * * i=2
  * * * i=3
* * * * i=n

Pattern 6:
1
1 2
1 2 3
1 2 3 4 
1 2 3 4 5

Pattern 7:
1 2 3 4 5
1 2 3 4 
1 2 3 
1 2 
1 

Pattern 8:
1 
2 3 
4 5 6 
7 8 9 10 
11 12 13 14 15 

Pattern 9:
1 
0 1
1 0 1
0 1 0 1
1 0 1 0 1
 */

public class patterns {
    static void solidRectangle(int n, int m) {
        // Outer loop
        for (int i = 1; i <= n; i++) {
            // Inner Loop
            for (int j = 1; j <= m; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void hollowRectangle(int n, int m) {
        // Outer loop

        for (int i = 1; i <= n; i++) {
            // Inner Loop:
            for (int j = 1; j <= m; j++) {
                if (i == 1 || i == n || j == 1 || j == m) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    }

    static void halfPyramid(int n) {
        // Outer loop:
        for (int i = 1; i <= n; i++) {
            // Inner loop:
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void inverted_halfPyramid(int n) {
        // Outer loop:
        for (int i = n; i >= 1; i--) {
            // Inner loop:
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void inverted_halfPyramid180(int n) {
        // Outer loop
        for (int i = 1; i <= n; i++) {
            // Inner Loop
            for (int j = 1; j <= n; j++) {

                if (n - i >= j) { // we can also use:if(n-j>=i) as condition
                    System.out.print("  ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }

    static void halfPyramidwith_Numbers(int n) {
        // Outer loop:
        for (int i = 1; i <= n; i++) {
            // Inner loop:
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    static void inverted_halfPyramidwith_Numbers(int n) {
        // Outer loop:
        for (int i = n; i >= 1; i--) {
            // Inner loop:
            for (int j = 1; j <= i; j++) {

                System.out.print(j + " ");

            }
            System.out.println();
        }
    }

    static void Floyd_Triangle(int n) {
        // Outer loop:
        int num = 1;
        for (int i = 1; i <= n; i++) {
            // Inner loop:
            for (int j = 1; j <= i; j++) {

                System.out.print(num + " ");
                num++;

            }
            System.out.println();
        }
    }

    static void zero_oneTriangle(int n) {
        // Outer loop:

        for (int i = 1; i <= n; i++) {
            // Inner loop:
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print(1 + " ");
                } else {
                    System.out.print(0 + " ");
                }
            }
            System.out.println();

        }
    }

    public static void main(String[] args) {
        int n = 5; // n = rows
        int m = 5; // m = columns
        zero_oneTriangle(n);
        System.out.println();
        Floyd_Triangle(n);
        System.out.println();
        inverted_halfPyramidwith_Numbers(n);
        System.out.println();
        halfPyramidwith_Numbers(n);
        System.out.println();
        inverted_halfPyramid180(n);
        System.out.println();
        inverted_halfPyramid(n);
        System.out.println();
        halfPyramid(n);
        System.out.println();
        hollowRectangle(n, m);
        System.out.println();
        solidRectangle(n, m);
        System.out.println();

    }

}