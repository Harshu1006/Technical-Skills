
// to form matirix

import java.util.Scanner;
public class MatrixFormation {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows");
        int row = sc.nextInt();// row 
        System.out.println("Enter the number of columns");
        int col = sc.nextInt();// column

        int arr[][] = new int[row][col];
        System.out.println("Enter the elements of the matrix");
        for (int i=0; i<row; i++) {
            for (int j=0; j<col; j++) {
                arr[i][j] = sc.nextInt();
            }
         
        }
        System.out.println("The matrix is");
        for (int i=0; i<row; i++) {
            for (int j=0; j<col; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
}
