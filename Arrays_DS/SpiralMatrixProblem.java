package Arrays_DS;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrixProblem {
    public static void main(String[] args) {
        int matrix[][] = {
                { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 }
                /*
                 * { 1, 2, 3, 4 },
                 * { 5, 6, 7, 8 },
                 * { 9, 10, 11, 12 },
                 * { 13, 14, 15, 16 }
                 */
        };

        int startRow = 0,
                startCol = 0,
                endRow = matrix.length - 1,
                endCol = matrix[0].length - 1;
        List<Integer> collectionll = new ArrayList<>();


        while (startRow <= endRow && startCol <= endCol) {
            // top
            for (int j = startCol; j <= endCol; j++) {
                collectionll.add(matrix[startRow][j]);
            }

            // right
            for (int i = startRow + 1; i <= endRow; i++) {
                collectionll.add(matrix[i][endCol]);
            }

            // bottom
            for (int j = endCol - 1; j >= startCol; j--) {
                if (startRow == endRow) {
                    break;
                }
                collectionll.add(matrix[endRow][j]);
            }

            // left
            for (int i = endRow - 1; i >= startRow; i--) {
                if (startCol == endCol) {
                    break;
                }
                collectionll.add(matrix[i][startCol]);
            }
            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }
        System.out.println();

        System.out.println(collectionll);
    }
}
