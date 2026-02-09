import java.util.Scanner;

public class LowerDiagonalSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int sum = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                sum += matrix[i][j];
            }
        }

        System.out.println("Sum of lower diagonal elements = " + sum);
    }
}

