package Arrays_DS;

public class SearchinSortedMatrix {
    public static void search(int matrix[][], int target) {

        int startRow = 0,
                startCol = 0,
                endRow = matrix.length - 1,
                endCol = matrix[0].length - 1;

        while (startRow <= endRow && startCol <= endCol) {
            // top
            for (int j = startCol; j <= endCol; j++) {
                if (target == matrix[startRow][j]) {
                    System.out.print(startRow + "," + j);
                    return;
                }
            }

            // right
            for (int i = startRow + 1; i <= endRow; i++) {
                if (target == matrix[i][endCol]) {

                    System.out.print(i + "," + endCol);
                    return;
                }
            }

            // bottom
            for (int j = endCol - 1; j >= startCol; j--) {
                if (target == matrix[endRow][j]) {
                    System.out.print(endRow + "," + j);
                    return;

                }
            }

            // left
            for (int i = endRow - 1; i >= startRow; i--) {
                if (target == matrix[i][startCol]) {
                    System.out.print(i + "," + startCol);

                    return;
                }
            }
            startCol++;
            startRow++;
            endCol--;
            endRow--;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 10, 20, 30, 40 },
                { 15, 25, 35, 45 },
                { 27, 29, 37, 48 },
                { 32, 33, 39, 50 }
        };
        search(matrix,29);
    }
}
