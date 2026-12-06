
import java.util.Scanner;

public class Main {

    public static long determinant(int[][] matrix) {
        int n = matrix.length;

        if (n == 1)
            return matrix[0][0];

        if (n == 2)
            return (long) matrix[0][0] * matrix[1][1]
                 - (long) matrix[0][1] * matrix[1][0];

        long det = 0;

        for (int j = 0; j < n; j++) {

            int[][] minor = new int[n - 1][n - 1];

            for (int r = 1; r < n; r++) {
                int col = 0;

                for (int c = 0; c < n; c++) {
                    if (c != j) {
                        minor[r - 1][col] = matrix[r][c];
                        col++;
                    }
                }
            }

            int sign = (j % 2 == 0) ? 1 : -1;

            det += (long) sign * matrix[0][j]
                    * determinant(minor);
        }

        return det;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter matrix size: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Invalid matrix size");
            return;
        }

        int[][] matrix = new int[n][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Determinant: " 
                + determinant(matrix));

        scanner.close();
    }
}
